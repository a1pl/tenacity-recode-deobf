package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;

public class GuiLockIconButton extends GuiButton {
    private boolean field_175231_o = false;

    public GuiLockIconButton(int par0, int par1, int par2) {
        super(par0, par1, par2, 20, 20, "");
    }

    public boolean func_175230_c() {
        return this.field_175231_o;
    }

    public void func_175229_b(boolean par0) {
        this.field_175231_o = par0;
    }

    @Override
    public void drawButton(Minecraft par0, int par1, int par2) {
        if (this.visible) {
            par0.getTextureManager().bindTexture(GuiButton.buttonTextures);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            boolean var4 = par1 >= this.xPosition
                && par2 >= this.yPosition
                && par1 < this.xPosition + this.width
                && par2 < this.yPosition + this.height;
            GuiLockIconButton.Icon var5;
            if (this.field_175231_o) {
                if (!this.enabled) {
                    var5 = GuiLockIconButton.Icon.LOCKED_DISABLED;
                } else if (var4) {
                    var5 = GuiLockIconButton.Icon.LOCKED_HOVER;
                } else {
                    var5 = GuiLockIconButton.Icon.LOCKED;
                }
            } else if (!this.enabled) {
                var5 = GuiLockIconButton.Icon.UNLOCKED_DISABLED;
            } else if (var4) {
                var5 = GuiLockIconButton.Icon.UNLOCKED_HOVER;
            } else {
                var5 = GuiLockIconButton.Icon.UNLOCKED;
            }

            this.drawTexturedModalRect(
                this.xPosition, this.yPosition, var5.func_178910_a(), var5.func_178912_b(), this.width, this.height
            );
        }
    }

    enum Icon {
        LOCKED(0, 146),
        LOCKED_HOVER(0, 166),
        LOCKED_DISABLED(0, 186),
        UNLOCKED(20, 146),
        UNLOCKED_HOVER(20, 166),
        UNLOCKED_DISABLED(20, 186);

        private final int field_178914_g;
        private final int field_178920_h;

        Icon(int par2, int par3) {
            this.field_178914_g = par2;
            this.field_178920_h = par3;
        }

        public int func_178910_a() {
            return this.field_178914_g;
        }

        public int func_178912_b() {
            return this.field_178920_h;
        }
    }
}
