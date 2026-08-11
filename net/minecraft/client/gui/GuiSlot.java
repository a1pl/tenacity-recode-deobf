package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.MathHelper;
import org.lwjglx.input.Mouse;

public abstract class GuiSlot {
    protected final Minecraft mc;
    protected int width;
    protected int height;
    protected int top;
    protected int bottom;
    protected int right;
    protected int left;
    protected final int slotHeight;
    private int scrollUpButtonID;
    private int scrollDownButtonID;
    protected int mouseX;
    protected int mouseY;
    protected boolean field_148163_i = true;
    protected int initialClickY = -2;
    protected float scrollMultiplier;
    protected float amountScrolled;
    protected int selectedElement = -1;
    protected long lastClicked;
    protected boolean field_178041_q = true;
    protected boolean showSelectionBox = true;
    protected boolean hasListHeader;
    protected int headerPadding;
    private boolean enabled = true;

    public GuiSlot(Minecraft par0, int par1, int par2, int par3, int par4, int par5) {
        this.mc = par0;
        this.width = par1;
        this.height = par2;
        this.top = par3;
        this.bottom = par4;
        this.slotHeight = par5;
        this.left = 0;
        this.right = par1;
    }

    public void setDimensions(int par0, int par1, int par2, int par3) {
        this.width = par0;
        this.height = par1;
        this.top = par2;
        this.bottom = par3;
        this.left = 0;
        this.right = par0;
    }

    public void setShowSelectionBox(boolean par0) {
        this.showSelectionBox = par0;
    }

    protected void setHasListHeader(boolean par0, int par1) {
        this.hasListHeader = par0;
        this.headerPadding = par1;
        if (!par0) {
            this.headerPadding = 0;
        }
    }

    protected abstract int getSize();

    protected abstract void elementClicked(int par0, boolean par1, int par2, int par3);

    protected abstract boolean isSelected(int par0);

    protected int getContentHeight() {
        return this.getSize() * this.slotHeight + this.headerPadding;
    }

    protected abstract void drawBackground();

    protected void func_178040_a(int par0, int par1, int par2) {
    }

    protected abstract void drawSlot(int par0, int par1, int par2, int par3, int par4, int par5);

    protected void drawListHeader(int par0, int par1, Tessellator par2) {
    }

    protected void func_148132_a(int par0, int par1) {
    }

    protected void func_148142_b(int par0, int par1) {
    }

    public int getSlotIndexFromScreenCoords(int par0, int par1) {
        int var3 = this.left + this.width / 2 - this.getListWidth() / 2;
        int var4 = this.left + this.width / 2 + this.getListWidth() / 2;
        int var5 = par1 - this.top - this.headerPadding + (int)this.amountScrolled - 4;
        int var6 = var5 / this.slotHeight;
        return par0 < this.getScrollBarX()
                && par0 >= var3
                && par0 <= var4
                && var6 >= 0
                && var5 >= 0
                && var6 < this.getSize()
            ? var6
            : -1;
    }

    public void registerScrollButtons(int par0, int par1) {
        this.scrollUpButtonID = par0;
        this.scrollDownButtonID = par1;
    }

    protected void bindAmountScrolled() {
        this.amountScrolled = MathHelper.clamp_float(this.amountScrolled, 0.0F, this.func_148135_f());
    }

    public int func_148135_f() {
        return Math.max(0, this.getContentHeight() - (this.bottom - this.top - 4));
    }

    public int getAmountScrolled() {
        return (int)this.amountScrolled;
    }

    public boolean isMouseYWithinSlotBounds(int par0) {
        return par0 >= this.top && par0 <= this.bottom && this.mouseX >= this.left && this.mouseX <= this.right;
    }

    public void scrollBy(int par0) {
        this.amountScrolled += par0;
        this.bindAmountScrolled();
        this.initialClickY = -2;
    }

    public void actionPerformed(GuiButton par0) {
        if (par0.enabled) {
            if (par0.id == this.scrollUpButtonID) {
                this.amountScrolled = this.amountScrolled - this.slotHeight * 2 / 3;
                this.initialClickY = -2;
                this.bindAmountScrolled();
            } else if (par0.id == this.scrollDownButtonID) {
                this.amountScrolled = this.amountScrolled + this.slotHeight * 2 / 3;
                this.initialClickY = -2;
                this.bindAmountScrolled();
            }
        }
    }

    public void drawScreen(int par0, int par1, float par2) {
        if (this.field_178041_q) {
            this.mouseX = par0;
            this.mouseY = par1;
            this.drawBackground();
            int var4 = this.getScrollBarX();
            int var5 = var4 + 6;
            this.bindAmountScrolled();
            GlStateManager.disableLighting();
            GlStateManager.disableFog();
            Tessellator var6 = Tessellator.getInstance();
            WorldRenderer var7 = var6.getWorldRenderer();
            this.drawContainerBackground(var6);
            int var8 = this.left + this.width / 2 - this.getListWidth() / 2 + 2;
            int var9 = this.top + 4 - (int)this.amountScrolled;
            if (this.hasListHeader) {
                this.drawListHeader(var8, var9, var6);
            }

            this.drawSelectionBox(var8, var9, par0, par1);
            GlStateManager.disableDepth();
            byte var10 = 4;
            this.overlayBackground(0, this.top, 255, 255);
            this.overlayBackground(this.bottom, this.height, 255, 255);
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
            GlStateManager.disableAlpha();
            GlStateManager.shadeModel(7425);
            GlStateManager.disableTexture2D();
            var7.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
            var7.pos(this.left, this.top + var10, 0.0).tex(0.0, 1.0).color(0, 0, 0, 0).endVertex();
            var7.pos(this.right, this.top + var10, 0.0).tex(1.0, 1.0).color(0, 0, 0, 0).endVertex();
            var7.pos(this.right, this.top, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).endVertex();
            var7.pos(this.left, this.top, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).endVertex();
            var6.draw();
            var7.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
            var7.pos(this.left, this.bottom, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).endVertex();
            var7.pos(this.right, this.bottom, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).endVertex();
            var7.pos(this.right, this.bottom - var10, 0.0).tex(1.0, 0.0).color(0, 0, 0, 0).endVertex();
            var7.pos(this.left, this.bottom - var10, 0.0).tex(0.0, 0.0).color(0, 0, 0, 0).endVertex();
            var6.draw();
            int var11 = this.func_148135_f();
            if (var11 > 0) {
                int var12 = (this.bottom - this.top) * (this.bottom - this.top) / this.getContentHeight();
                var12 = MathHelper.clamp_int(var12, 32, this.bottom - this.top - 8);
                int var13 = (int)this.amountScrolled * (this.bottom - this.top - var12) / var11 + this.top;
                if (var13 < this.top) {
                    var13 = this.top;
                }

                var7.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
                var7.pos(var4, this.bottom, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).endVertex();
                var7.pos(var5, this.bottom, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).endVertex();
                var7.pos(var5, this.top, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).endVertex();
                var7.pos(var4, this.top, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).endVertex();
                var6.draw();
                var7.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
                var7.pos(var4, var13 + var12, 0.0).tex(0.0, 1.0).color(128, 128, 128, 255).endVertex();
                var7.pos(var5, var13 + var12, 0.0).tex(1.0, 1.0).color(128, 128, 128, 255).endVertex();
                var7.pos(var5, var13, 0.0).tex(1.0, 0.0).color(128, 128, 128, 255).endVertex();
                var7.pos(var4, var13, 0.0).tex(0.0, 0.0).color(128, 128, 128, 255).endVertex();
                var6.draw();
                var7.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
                var7.pos(var4, var13 + var12 - 1, 0.0).tex(0.0, 1.0).color(192, 192, 192, 255).endVertex();
                var7.pos(var5 - 1, var13 + var12 - 1, 0.0).tex(1.0, 1.0).color(192, 192, 192, 255).endVertex();
                var7.pos(var5 - 1, var13, 0.0).tex(1.0, 0.0).color(192, 192, 192, 255).endVertex();
                var7.pos(var4, var13, 0.0).tex(0.0, 0.0).color(192, 192, 192, 255).endVertex();
                var6.draw();
            }

            this.func_148142_b(par0, par1);
            GlStateManager.enableTexture2D();
            GlStateManager.shadeModel(7424);
            GlStateManager.enableAlpha();
            GlStateManager.disableBlend();
        }
    }

    public void handleMouseInput() {
        if (this.isMouseYWithinSlotBounds(this.mouseY)) {
            if (Mouse.getEventButton() == 0
                && Mouse.getEventButtonState()
                && this.mouseY >= this.top
                && this.mouseY <= this.bottom) {
                int var1 = (this.width - this.getListWidth()) / 2;
                int var2 = (this.width + this.getListWidth()) / 2;
                int var3 = this.mouseY - this.top - this.headerPadding + (int)this.amountScrolled - 4;
                int var4 = var3 / this.slotHeight;
                if (var4 < this.getSize() && this.mouseX >= var1 && this.mouseX <= var2 && var4 >= 0 && var3 >= 0) {
                    this.elementClicked(var4, false, this.mouseX, this.mouseY);
                    this.selectedElement = var4;
                } else if (this.mouseX >= var1 && this.mouseX <= var2 && var3 < 0) {
                    this.func_148132_a(this.mouseX - var1, this.mouseY - this.top + (int)this.amountScrolled - 4);
                }
            }

            if (!Mouse.isButtonDown(0) || !this.getEnabled()) {
                this.initialClickY = -1;
            } else if (this.initialClickY == -1) {
                boolean var10 = true;
                if (this.mouseY >= this.top && this.mouseY <= this.bottom) {
                    int var12 = (this.width - this.getListWidth()) / 2;
                    int var13 = (this.width + this.getListWidth()) / 2;
                    int var14 = this.mouseY - this.top - this.headerPadding + (int)this.amountScrolled - 4;
                    int var5 = var14 / this.slotHeight;
                    if (var5 < this.getSize()
                        && this.mouseX >= var12
                        && this.mouseX <= var13
                        && var5 >= 0
                        && var14 >= 0) {
                        boolean var6 = var5 == this.selectedElement
                            && Minecraft.getSystemTime() - this.lastClicked < 250L;
                        this.elementClicked(var5, var6, this.mouseX, this.mouseY);
                        this.selectedElement = var5;
                        this.lastClicked = Minecraft.getSystemTime();
                    } else if (this.mouseX >= var12 && this.mouseX <= var13 && var14 < 0) {
                        this.func_148132_a(this.mouseX - var12, this.mouseY - this.top + (int)this.amountScrolled - 4);
                        var10 = false;
                    }

                    int var15 = this.getScrollBarX();
                    int var7 = var15 + 6;
                    if (this.mouseX >= var15 && this.mouseX <= var7) {
                        this.scrollMultiplier = -1.0F;
                        int var8 = this.func_148135_f();
                        if (var8 < 1) {
                            var8 = 1;
                        }

                        int var9 = (int)(
                            (float)((this.bottom - this.top) * (this.bottom - this.top)) / this.getContentHeight()
                        );
                        var9 = MathHelper.clamp_int(var9, 32, this.bottom - this.top - 8);
                        this.scrollMultiplier = this.scrollMultiplier / ((float)(this.bottom - this.top - var9) / var8);
                    } else {
                        this.scrollMultiplier = 1.0F;
                    }

                    if (var10) {
                        this.initialClickY = this.mouseY;
                    } else {
                        this.initialClickY = -2;
                    }
                } else {
                    this.initialClickY = -2;
                }
            } else if (this.initialClickY >= 0) {
                this.amountScrolled = this.amountScrolled - (this.mouseY - this.initialClickY) * this.scrollMultiplier;
                this.initialClickY = this.mouseY;
            }

            int var11 = Mouse.getEventDWheel();
            if (var11 != 0) {
                if (var11 > 0) {
                    var11 = -1;
                } else if (var11 < 0) {
                    var11 = 1;
                }

                this.amountScrolled = this.amountScrolled + var11 * this.slotHeight / 2;
            }
        }
    }

    public void setEnabled(boolean par0) {
        this.enabled = par0;
    }

    public boolean getEnabled() {
        return this.enabled;
    }

    public int getListWidth() {
        return 220;
    }

    protected void drawSelectionBox(int par0, int par1, int par2, int par3) {
        int var5 = this.getSize();
        Tessellator var6 = Tessellator.getInstance();
        WorldRenderer var7 = var6.getWorldRenderer();

        for (int var8 = 0; var8 < var5; var8++) {
            int var9 = par1 + var8 * this.slotHeight + this.headerPadding;
            int var10 = this.slotHeight - 4;
            if (var9 > this.bottom || var9 + var10 < this.top) {
                this.func_178040_a(var8, par0, var9);
            }

            if (this.showSelectionBox && this.isSelected(var8)) {
                int var11 = this.left + (this.width / 2 - this.getListWidth() / 2);
                int var12 = this.left + this.width / 2 + this.getListWidth() / 2;
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                GlStateManager.disableTexture2D();
                var7.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
                var7.pos(var11, var9 + var10 + 2, 0.0).tex(0.0, 1.0).color(128, 128, 128, 255).endVertex();
                var7.pos(var12, var9 + var10 + 2, 0.0).tex(1.0, 1.0).color(128, 128, 128, 255).endVertex();
                var7.pos(var12, var9 - 2, 0.0).tex(1.0, 0.0).color(128, 128, 128, 255).endVertex();
                var7.pos(var11, var9 - 2, 0.0).tex(0.0, 0.0).color(128, 128, 128, 255).endVertex();
                var7.pos(var11 + 1, var9 + var10 + 1, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).endVertex();
                var7.pos(var12 - 1, var9 + var10 + 1, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).endVertex();
                var7.pos(var12 - 1, var9 - 1, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).endVertex();
                var7.pos(var11 + 1, var9 - 1, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).endVertex();
                var6.draw();
                GlStateManager.enableTexture2D();
            }

            if (!(this instanceof GuiResourcePackList) || var9 >= this.top - this.slotHeight && var9 <= this.bottom) {
                this.drawSlot(var8, par0, var9, var10, par2, par3);
            }
        }
    }

    protected int getScrollBarX() {
        return this.width / 2 + 124;
    }

    protected void overlayBackground(int par0, int par1, int par2, int par3) {
        Tessellator var5 = Tessellator.getInstance();
        WorldRenderer var6 = var5.getWorldRenderer();
        this.mc.getTextureManager().bindTexture(Gui.optionsBackground);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        float var7 = 32.0F;
        var6.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        var6.pos(this.left, par1, 0.0).tex(0.0, par1 / 32.0F).color(64, 64, 64, par3).endVertex();
        var6.pos(this.left + this.width, par1, 0.0)
            .tex(this.width / 32.0F, par1 / 32.0F)
            .color(64, 64, 64, par3)
            .endVertex();
        var6.pos(this.left + this.width, par0, 0.0)
            .tex(this.width / 32.0F, par0 / 32.0F)
            .color(64, 64, 64, par2)
            .endVertex();
        var6.pos(this.left, par0, 0.0).tex(0.0, par0 / 32.0F).color(64, 64, 64, par2).endVertex();
        var5.draw();
    }

    public void setSlotXBoundsFromLeft(int par0) {
        this.left = par0;
        this.right = par0 + this.width;
    }

    public int getSlotHeight() {
        return this.slotHeight;
    }

    protected void drawContainerBackground(Tessellator par0) {
        WorldRenderer var2 = par0.getWorldRenderer();
        this.mc.getTextureManager().bindTexture(Gui.optionsBackground);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        float var3 = 32.0F;
        var2.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        var2.pos(this.left, this.bottom, 0.0)
            .tex(this.left / var3, (this.bottom + (int)this.amountScrolled) / var3)
            .color(32, 32, 32, 255)
            .endVertex();
        var2.pos(this.right, this.bottom, 0.0)
            .tex(this.right / var3, (this.bottom + (int)this.amountScrolled) / var3)
            .color(32, 32, 32, 255)
            .endVertex();
        var2.pos(this.right, this.top, 0.0)
            .tex(this.right / var3, (this.top + (int)this.amountScrolled) / var3)
            .color(32, 32, 32, 255)
            .endVertex();
        var2.pos(this.left, this.top, 0.0)
            .tex(this.left / var3, (this.top + (int)this.amountScrolled) / var3)
            .color(32, 32, 32, 255)
            .endVertex();
        par0.draw();
    }
}
