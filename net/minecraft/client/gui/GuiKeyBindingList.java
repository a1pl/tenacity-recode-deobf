package net.minecraft.client.gui;

import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.EnumChatFormatting;
import org.apache.commons.lang3.ArrayUtils;

public class GuiKeyBindingList extends GuiListExtended {
    private final GuiControls field_148191_k;
    private final Minecraft mc;
    private final GuiListExtended.IGuiListEntry[] listEntries;
    private int maxListLabelWidth = 0;

    public GuiKeyBindingList(GuiControls par0, Minecraft par1) {
        super(par1, par0.width, par0.height, 63, par0.height - 32, 20);
        this.field_148191_k = par0;
        this.mc = par1;
        KeyBinding[] var3 = (KeyBinding[])ArrayUtils.clone(par1.gameSettings.keyBindings);
        this.listEntries = new GuiListExtended.IGuiListEntry[var3.length + KeyBinding.getKeybinds().size()];
        Arrays.sort(var3);
        int var4 = 0;
        String var5 = null;

        for (KeyBinding var9 : var3) {
            String var10 = var9.getKeyCategory();
            if (!var10.equals(var5)) {
                var5 = var10;
                this.listEntries[var4++] = new GuiKeyBindingList.CategoryEntry(var10);
            }

            int var11 = (int)par1.fontRendererObj.getStringWidth(I18n.format(var9.getKeyDescription()));
            if (var11 > this.maxListLabelWidth) {
                this.maxListLabelWidth = var11;
            }

            this.listEntries[var4++] = new GuiKeyBindingList.KeyEntry(var9);
        }
    }

    @Override
    protected int getSize() {
        return this.listEntries.length;
    }

    @Override
    public GuiListExtended.IGuiListEntry getListEntry(int par0) {
        return this.listEntries[par0];
    }

    @Override
    protected int getScrollBarX() {
        return super.getScrollBarX() + 15;
    }

    @Override
    public int getListWidth() {
        return super.getListWidth() + 32;
    }

    public class CategoryEntry implements GuiListExtended.IGuiListEntry {
        private final String labelText;
        private final int labelWidth;

        public CategoryEntry(String par1) {
            this.labelText = I18n.format(par1);
            this.labelWidth = (int)GuiKeyBindingList.this.mc.fontRendererObj.getStringWidth(this.labelText);
        }

        @Override
        public void drawEntry(int par0, int par1, int par2, int par3, int par4, int par5, int par6, boolean par7) {
            GuiKeyBindingList.this.mc
                .fontRendererObj
                .drawString(
                    this.labelText,
                    GuiKeyBindingList.this.mc.currentScreen.width / 2 - this.labelWidth / 2,
                    par2 + par4 - GuiKeyBindingList.this.mc.fontRendererObj.FONT_HEIGHT - 1,
                    16777215
                );
        }

        @Override
        public boolean mousePressed(int par0, int par1, int par2, int par3, int par4, int par5) {
            return false;
        }

        @Override
        public void mouseReleased(int par0, int par1, int par2, int par3, int par4, int par5) {
        }

        @Override
        public void setSelected(int par0, int par1, int par2) {
        }
    }

    public class KeyEntry implements GuiListExtended.IGuiListEntry {
        private final KeyBinding keybinding;
        private final String keyDesc;
        private final GuiButton btnChangeKeyBinding;
        private final GuiButton btnReset;

        private KeyEntry(KeyBinding par1) {
            this.keybinding = par1;
            this.keyDesc = I18n.format(par1.getKeyDescription());
            this.btnChangeKeyBinding = new GuiButton(0, 0, 0, 75, 20, I18n.format(par1.getKeyDescription()));
            this.btnReset = new GuiButton(0, 0, 0, 50, 20, I18n.format("controls.reset"));
        }

        @Override
        public void drawEntry(int par0, int par1, int par2, int par3, int par4, int par5, int par6, boolean par7) {
            boolean var9 = GuiKeyBindingList.this.field_148191_k.buttonId == this.keybinding;
            GuiKeyBindingList.this.mc
                .fontRendererObj
                .drawString(
                    this.keyDesc,
                    par1 + 90 - GuiKeyBindingList.this.maxListLabelWidth,
                    par2 + par4 / 2 - GuiKeyBindingList.this.mc.fontRendererObj.FONT_HEIGHT / 2,
                    16777215
                );
            this.btnReset.xPosition = par1 + 190;
            this.btnReset.yPosition = par2;
            this.btnReset.enabled = this.keybinding.getKeyCode() != this.keybinding.getKeyCodeDefault();
            this.btnReset.drawButton(GuiKeyBindingList.this.mc, par5, par6);
            this.btnChangeKeyBinding.xPosition = par1 + 105;
            this.btnChangeKeyBinding.yPosition = par2;
            this.btnChangeKeyBinding.displayString = GameSettings.getKeyDisplayString(this.keybinding.getKeyCode());
            boolean var10 = false;
            if (this.keybinding.getKeyCode() != 0) {
                for (KeyBinding var14 : GuiKeyBindingList.this.mc.gameSettings.keyBindings) {
                    if (var14 != this.keybinding && var14.getKeyCode() == this.keybinding.getKeyCode()) {
                        var10 = true;
                        break;
                    }
                }
            }

            if (var9) {
                this.btnChangeKeyBinding.displayString = EnumChatFormatting.WHITE
                    + "> "
                    + EnumChatFormatting.YELLOW
                    + this.btnChangeKeyBinding.displayString
                    + EnumChatFormatting.WHITE
                    + " <";
            } else if (var10) {
                this.btnChangeKeyBinding.displayString = EnumChatFormatting.RED
                    + this.btnChangeKeyBinding.displayString;
            }

            this.btnChangeKeyBinding.drawButton(GuiKeyBindingList.this.mc, par5, par6);
        }

        @Override
        public boolean mousePressed(int par0, int par1, int par2, int par3, int par4, int par5) {
            if (this.btnChangeKeyBinding.mousePressed(GuiKeyBindingList.this.mc, par1, par2)) {
                GuiKeyBindingList.this.field_148191_k.buttonId = this.keybinding;
                return true;
            } else if (this.btnReset.mousePressed(GuiKeyBindingList.this.mc, par1, par2)) {
                GuiKeyBindingList.this.mc
                    .gameSettings
                    .setOptionKeyBinding(this.keybinding, this.keybinding.getKeyCodeDefault());
                KeyBinding.resetKeyBindingArrayAndHash();
                return true;
            } else {
                return false;
            }
        }

        @Override
        public void mouseReleased(int par0, int par1, int par2, int par3, int par4, int par5) {
            this.btnChangeKeyBinding.mouseReleased(par1, par2);
            this.btnReset.mouseReleased(par1, par2);
        }

        @Override
        public void setSelected(int par0, int par1, int par2) {
        }
    }
}
