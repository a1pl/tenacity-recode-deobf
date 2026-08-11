package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;

public class GuiOptionsRowList extends GuiListExtended {
    private final List<GuiOptionsRowList.Row> field_148184_k = Lists.newArrayList();

    public GuiOptionsRowList(
        Minecraft par0, int par1, int par2, int par3, int par4, int par5, GameSettings.Options... par6
    ) {
        super(par0, par1, par2, par3, par4, par5);
        this.field_148163_i = false;

        for (byte var8 = 0; var8 < par6.length; var8 += 2) {
            GameSettings.Options var9 = par6[var8];
            GameSettings.Options var10 = var8 < par6.length - 1 ? par6[var8 + 1] : null;
            GuiButton var11 = this.func_148182_a(par0, par1 / 2 - 155, 0, var9);
            GuiButton var12 = this.func_148182_a(par0, par1 / 2 - 155 + 160, 0, var10);
            this.field_148184_k.add(new GuiOptionsRowList.Row(var11, var12));
        }
    }

    private GuiButton func_148182_a(Minecraft par0, int par1, int par2, GameSettings.Options par3) {
        if (par3 == null) {
            return null;
        }

        int var5 = par3.returnEnumOrdinal();
        return par3.getEnumFloat()
            ? new GuiOptionSlider(var5, par1, par2, par3)
            : new GuiOptionButton(var5, par1, par2, par3, par0.gameSettings.getKeyBinding(par3));
    }

    public GuiOptionsRowList.Row getListEntry(int par0) {
        return this.field_148184_k.get(par0);
    }

    @Override
    protected int getSize() {
        return this.field_148184_k.size();
    }

    @Override
    public int getListWidth() {
        return 400;
    }

    @Override
    protected int getScrollBarX() {
        return super.getScrollBarX() + 32;
    }

    public static class Row implements GuiListExtended.IGuiListEntry {
        private final Minecraft field_148325_a = Minecraft.getMinecraft();
        private final GuiButton field_148323_b;
        private final GuiButton field_148324_c;

        public Row(GuiButton par0, GuiButton par1) {
            this.field_148323_b = par0;
            this.field_148324_c = par1;
        }

        @Override
        public void drawEntry(int par0, int par1, int par2, int par3, int par4, int par5, int par6, boolean par7) {
            if (this.field_148323_b != null) {
                this.field_148323_b.yPosition = par2;
                this.field_148323_b.drawButton(this.field_148325_a, par5, par6);
            }

            if (this.field_148324_c != null) {
                this.field_148324_c.yPosition = par2;
                this.field_148324_c.drawButton(this.field_148325_a, par5, par6);
            }
        }

        @Override
        public boolean mousePressed(int par0, int par1, int par2, int par3, int par4, int par5) {
            if (this.field_148323_b.mousePressed(this.field_148325_a, par1, par2)) {
                if (this.field_148323_b instanceof GuiOptionButton) {
                    this.field_148325_a
                        .gameSettings
                        .setOptionValue(((GuiOptionButton)this.field_148323_b).returnEnumOptions(), 1);
                    this.field_148323_b.displayString = this.field_148325_a
                        .gameSettings
                        .getKeyBinding(GameSettings.Options.getEnumOptions(this.field_148323_b.id));
                }

                return true;
            } else if (this.field_148324_c != null && this.field_148324_c.mousePressed(this.field_148325_a, par1, par2)
                )
             {
                if (this.field_148324_c instanceof GuiOptionButton) {
                    this.field_148325_a
                        .gameSettings
                        .setOptionValue(((GuiOptionButton)this.field_148324_c).returnEnumOptions(), 1);
                    this.field_148324_c.displayString = this.field_148325_a
                        .gameSettings
                        .getKeyBinding(GameSettings.Options.getEnumOptions(this.field_148324_c.id));
                }

                return true;
            } else {
                return false;
            }
        }

        @Override
        public void mouseReleased(int par0, int par1, int par2, int par3, int par4, int par5) {
            if (this.field_148323_b != null) {
                this.field_148323_b.mouseReleased(par1, par2);
            }

            if (this.field_148324_c != null) {
                this.field_148324_c.mouseReleased(par1, par2);
            }
        }

        @Override
        public void setSelected(int par0, int par1, int par2) {
        }
    }
}
