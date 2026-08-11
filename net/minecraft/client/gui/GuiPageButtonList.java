package net.minecraft.client.gui;

import com.google.common.base.MoreObjects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.IntHashMap;

public class GuiPageButtonList extends GuiListExtended {
    private final List<GuiPageButtonList.GuiEntry> field_178074_u = Lists.newArrayList();
    private final IntHashMap<Gui> field_178073_v = new IntHashMap<>();
    private final List<GuiTextField> field_178072_w = Lists.newArrayList();
    private final GuiPageButtonList.GuiListEntry[][] field_178078_x;
    private int field_178077_y;
    private GuiPageButtonList.GuiResponder field_178076_z;
    private Gui field_178075_A;

    public GuiPageButtonList(
        Minecraft par0,
        int par1,
        int par2,
        int par3,
        int par4,
        int par5,
        GuiPageButtonList.GuiResponder par6,
        GuiPageButtonList.GuiListEntry[]... par7
    ) {
        super(par0, par1, par2, par3, par4, par5);
        this.field_178076_z = par6;
        this.field_178078_x = par7;
        this.field_148163_i = false;
        this.func_178069_s();
        this.func_178055_t();
    }

    private void func_178069_s() {
        for (GuiPageButtonList.GuiListEntry[] var4 : this.field_178078_x) {
            for (byte var5 = 0; var5 < var4.length; var5 += 2) {
                GuiPageButtonList.GuiListEntry var6 = var4[var5];
                GuiPageButtonList.GuiListEntry var7 = var5 < var4.length - 1 ? var4[var5 + 1] : null;
                Gui var8 = this.func_178058_a(var6, 0, var7 == null);
                Gui var9 = this.func_178058_a(var7, 160, var6 == null);
                GuiPageButtonList.GuiEntry var10 = new GuiPageButtonList.GuiEntry(var8, var9);
                this.field_178074_u.add(var10);
                if (var6 != null && var8 != null) {
                    this.field_178073_v.addKey(var6.func_178935_b(), var8);
                    if (var8 instanceof GuiTextField) {
                        this.field_178072_w.add((GuiTextField)var8);
                    }
                }

                if (var7 != null && var9 != null) {
                    this.field_178073_v.addKey(var7.func_178935_b(), var9);
                    if (var9 instanceof GuiTextField) {
                        this.field_178072_w.add((GuiTextField)var9);
                    }
                }
            }
        }
    }

    private void func_178055_t() {
        this.field_178074_u.clear();

        for (byte var1 = 0; var1 < this.field_178078_x[this.field_178077_y].length; var1 += 2) {
            GuiPageButtonList.GuiListEntry var2 = this.field_178078_x[this.field_178077_y][var1];
            GuiPageButtonList.GuiListEntry var3 = var1 < this.field_178078_x[this.field_178077_y].length - 1
                ? this.field_178078_x[this.field_178077_y][var1 + 1]
                : null;
            Gui var4 = this.field_178073_v.lookup(var2.func_178935_b());
            Gui var5 = var3 != null ? this.field_178073_v.lookup(var3.func_178935_b()) : null;
            GuiPageButtonList.GuiEntry var6 = new GuiPageButtonList.GuiEntry(var4, var5);
            this.field_178074_u.add(var6);
        }
    }

    public void func_181156_c(int par0) {
        if (par0 != this.field_178077_y) {
            int var2 = this.field_178077_y;
            this.field_178077_y = par0;
            this.func_178055_t();
            this.func_178060_e(var2, par0);
            this.amountScrolled = 0.0F;
        }
    }

    public int func_178059_e() {
        return this.field_178077_y;
    }

    public int func_178057_f() {
        return this.field_178078_x.length;
    }

    public Gui func_178056_g() {
        return this.field_178075_A;
    }

    public void func_178071_h() {
        if (this.field_178077_y > 0) {
            this.func_181156_c(this.field_178077_y - 1);
        }
    }

    public void func_178064_i() {
        if (this.field_178077_y < this.field_178078_x.length - 1) {
            this.func_181156_c(this.field_178077_y + 1);
        }
    }

    public Gui func_178061_c(int par0) {
        return this.field_178073_v.lookup(par0);
    }

    private void func_178060_e(int par0, int par1) {
        for (GuiPageButtonList.GuiListEntry var6 : this.field_178078_x[par0]) {
            if (var6 != null) {
                this.func_178066_a(this.field_178073_v.lookup(var6.func_178935_b()), false);
            }
        }

        for (GuiPageButtonList.GuiListEntry var10 : this.field_178078_x[par1]) {
            if (var10 != null) {
                this.func_178066_a(this.field_178073_v.lookup(var10.func_178935_b()), true);
            }
        }
    }

    private void func_178066_a(Gui par0, boolean par1) {
        if (par0 instanceof GuiButton) {
            ((GuiButton)par0).visible = par1;
        } else if (par0 instanceof GuiTextField) {
            ((GuiTextField)par0).setVisible(par1);
        } else if (par0 instanceof GuiLabel) {
            ((GuiLabel)par0).visible = par1;
        }
    }

    private Gui func_178058_a(GuiPageButtonList.GuiListEntry par0, int par1, boolean par2) {
        return par0 instanceof GuiPageButtonList.GuiSlideEntry
            ? this.func_178067_a(this.width / 2 - 155 + par1, 0, (GuiPageButtonList.GuiSlideEntry)par0)
            : (
                par0 instanceof GuiPageButtonList.GuiButtonEntry
                    ? this.func_178065_a(this.width / 2 - 155 + par1, 0, (GuiPageButtonList.GuiButtonEntry)par0)
                    : (
                        par0 instanceof GuiPageButtonList.EditBoxEntry
                            ? this.func_178068_a(this.width / 2 - 155 + par1, 0, (GuiPageButtonList.EditBoxEntry)par0)
                            : (
                                par0 instanceof GuiPageButtonList.GuiLabelEntry
                                    ? this.func_178063_a(
                                        this.width / 2 - 155 + par1, 0, (GuiPageButtonList.GuiLabelEntry)par0, par2
                                    )
                                    : null
                            )
                    )
            );
    }

    public void func_181155_a(boolean par0) {
        for (GuiPageButtonList.GuiEntry var3 : this.field_178074_u) {
            if (var3.field_178029_b instanceof GuiButton) {
                ((GuiButton)var3.field_178029_b).enabled = par0;
            }

            if (var3.field_178030_c instanceof GuiButton) {
                ((GuiButton)var3.field_178030_c).enabled = par0;
            }
        }
    }

    @Override
    public boolean mouseClicked(int par0, int par1, int par2) {
        boolean var4 = super.mouseClicked(par0, par1, par2);
        int var5 = this.getSlotIndexFromScreenCoords(par0, par1);
        if (var5 >= 0) {
            GuiPageButtonList.GuiEntry var6 = this.getListEntry(var5);
            if (this.field_178075_A != var6.field_178028_d
                && this.field_178075_A != null
                && this.field_178075_A instanceof GuiTextField) {
                ((GuiTextField)this.field_178075_A).setFocused(false);
            }

            this.field_178075_A = var6.field_178028_d;
        }

        return var4;
    }

    private GuiSlider func_178067_a(int par0, int par1, GuiPageButtonList.GuiSlideEntry par2) {
        GuiSlider var4 = new GuiSlider(
            this.field_178076_z,
            par2.func_178935_b(),
            par0,
            par1,
            par2.func_178936_c(),
            par2.func_178943_e(),
            par2.func_178944_f(),
            par2.func_178942_g(),
            par2.func_178945_a()
        );
        var4.visible = par2.func_178934_d();
        return var4;
    }

    private GuiListButton func_178065_a(int par0, int par1, GuiPageButtonList.GuiButtonEntry par2) {
        GuiListButton var4 = new GuiListButton(
            this.field_178076_z, par2.func_178935_b(), par0, par1, par2.func_178936_c(), par2.func_178940_a()
        );
        var4.visible = par2.func_178934_d();
        return var4;
    }

    private GuiTextField func_178068_a(int par0, int par1, GuiPageButtonList.EditBoxEntry par2) {
        GuiTextField var4 = new GuiTextField(par2.func_178935_b(), this.mc.fontRendererObj, par0, par1, 150, 20);
        var4.setText(par2.func_178936_c());
        var4.func_175207_a(this.field_178076_z);
        var4.setVisible(par2.func_178934_d());
        var4.setValidator(par2.func_178950_a());
        return var4;
    }

    private GuiLabel func_178063_a(int par0, int par1, GuiPageButtonList.GuiLabelEntry par2, boolean par3) {
        GuiLabel var5;
        if (par3) {
            var5 = new GuiLabel(
                this.mc.fontRendererObj, par2.func_178935_b(), par0, par1, this.width - par0 * 2, 20, -1
            );
        } else {
            var5 = new GuiLabel(this.mc.fontRendererObj, par2.func_178935_b(), par0, par1, 150, 20, -1);
        }

        var5.visible = par2.func_178934_d();
        var5.func_175202_a(par2.func_178936_c());
        var5.setCentered();
        return var5;
    }

    public void func_178062_a(char par0, int par1) {
        if (this.field_178075_A instanceof GuiTextField) {
            GuiTextField var3 = (GuiTextField)this.field_178075_A;
            if (!GuiScreen.isKeyComboCtrlV(par1)) {
                if (par1 == 15) {
                    var3.setFocused(false);
                    int var4 = this.field_178072_w.indexOf(this.field_178075_A);
                    if (GuiScreen.isShiftKeyDown()) {
                        if (var4 == 0) {
                            var4 = this.field_178072_w.size() - 1;
                        } else {
                            var4--;
                        }
                    } else if (var4 == this.field_178072_w.size() - 1) {
                        var4 = 0;
                    } else {
                        var4++;
                    }

                    this.field_178075_A = this.field_178072_w.get(var4);
                    var3 = (GuiTextField)this.field_178075_A;
                    var3.setFocused(true);
                    float var5 = var3.yPosition + this.slotHeight;
                    float var6 = var3.yPosition;
                    if (var5 > this.bottom) {
                        this.amountScrolled = this.amountScrolled + (var5 - this.bottom);
                    } else if (var6 < this.top) {
                        this.amountScrolled = var6;
                    }
                } else {
                    var3.textboxKeyTyped(par0, par1);
                }
            } else {
                String var14 = GuiScreen.getClipboardString();
                String[] var15 = var14.split(";");
                int var16 = this.field_178072_w.indexOf(this.field_178075_A);
                int var7 = var16;

                for (String var11 : var15) {
                    this.field_178072_w.get(var7).setText(var11);
                    if (var7 == this.field_178072_w.size() - 1) {
                        var7 = 0;
                    } else {
                        var7++;
                    }

                    if (var7 == var16) {
                        break;
                    }
                }
            }
        }
    }

    public GuiPageButtonList.GuiEntry getListEntry(int par0) {
        return this.field_178074_u.get(par0);
    }

    @Override
    public int getSize() {
        return this.field_178074_u.size();
    }

    @Override
    public int getListWidth() {
        return 400;
    }

    @Override
    protected int getScrollBarX() {
        return super.getScrollBarX() + 32;
    }

    public static class EditBoxEntry extends GuiPageButtonList.GuiListEntry {
        private final Predicate<String> field_178951_a;

        public EditBoxEntry(int par0, String par1, boolean par2, Predicate<String> par3) {
            super(par0, par1, par2);
            this.field_178951_a = (Predicate<String>)MoreObjects.firstNonNull(par3, Predicates.alwaysTrue());
        }

        public Predicate<String> func_178950_a() {
            return this.field_178951_a;
        }
    }

    public static class GuiButtonEntry extends GuiPageButtonList.GuiListEntry {
        private final boolean field_178941_a;

        public GuiButtonEntry(int par0, String par1, boolean par2, boolean par3) {
            super(par0, par1, par2);
            this.field_178941_a = par3;
        }

        public boolean func_178940_a() {
            return this.field_178941_a;
        }
    }

    public static class GuiEntry implements GuiListExtended.IGuiListEntry {
        private final Minecraft field_178031_a = Minecraft.getMinecraft();
        private final Gui field_178029_b;
        private final Gui field_178030_c;
        private Gui field_178028_d;

        public GuiEntry(Gui par0, Gui par1) {
            this.field_178029_b = par0;
            this.field_178030_c = par1;
        }

        public Gui func_178022_a() {
            return this.field_178029_b;
        }

        public Gui func_178021_b() {
            return this.field_178030_c;
        }

        @Override
        public void drawEntry(int par0, int par1, int par2, int par3, int par4, int par5, int par6, boolean par7) {
            this.func_178017_a(this.field_178029_b, par2, par5, par6, false);
            this.func_178017_a(this.field_178030_c, par2, par5, par6, false);
        }

        private void func_178017_a(Gui par0, int par1, int par2, int par3, boolean par4) {
            if (par0 != null) {
                if (par0 instanceof GuiButton) {
                    this.func_178024_a((GuiButton)par0, par1, par2, par3, par4);
                } else if (par0 instanceof GuiTextField) {
                    this.func_178027_a((GuiTextField)par0, par1, par4);
                } else if (par0 instanceof GuiLabel) {
                    this.func_178025_a((GuiLabel)par0, par1, par2, par3, par4);
                }
            }
        }

        private void func_178024_a(GuiButton par0, int par1, int par2, int par3, boolean par4) {
            par0.yPosition = par1;
            if (!par4) {
                par0.drawButton(this.field_178031_a, par2, par3);
            }
        }

        private void func_178027_a(GuiTextField par0, int par1, boolean par2) {
            par0.yPosition = par1;
            if (!par2) {
                par0.drawTextBox();
            }
        }

        private void func_178025_a(GuiLabel par0, int par1, int par2, int par3, boolean par4) {
            par0.field_146174_h = par1;
            if (!par4) {
                par0.drawLabel(this.field_178031_a, par2, par3);
            }
        }

        @Override
        public void setSelected(int par0, int par1, int par2) {
            this.func_178017_a(this.field_178029_b, par2, 0, 0, true);
            this.func_178017_a(this.field_178030_c, par2, 0, 0, true);
        }

        @Override
        public boolean mousePressed(int par0, int par1, int par2, int par3, int par4, int par5) {
            boolean var7 = this.func_178026_a(this.field_178029_b, par1, par2, par3);
            boolean var8 = this.func_178026_a(this.field_178030_c, par1, par2, par3);
            return var7 || var8;
        }

        private boolean func_178026_a(Gui par0, int par1, int par2, int par3) {
            if (par0 == null) {
                return false;
            }

            if (par0 instanceof GuiButton) {
                return this.func_178023_a((GuiButton)par0, par1, par2, par3);
            }

            if (par0 instanceof GuiTextField) {
                this.func_178018_a((GuiTextField)par0, par1, par2, par3);
            }

            return false;
        }

        private boolean func_178023_a(GuiButton par0, int par1, int par2, int par3) {
            boolean var5 = par0.mousePressed(this.field_178031_a, par1, par2);
            if (var5) {
                this.field_178028_d = par0;
            }

            return var5;
        }

        private void func_178018_a(GuiTextField par0, int par1, int par2, int par3) {
            par0.mouseClicked(par1, par2, par3);
            if (par0.isFocused()) {
                this.field_178028_d = par0;
            }
        }

        @Override
        public void mouseReleased(int par0, int par1, int par2, int par3, int par4, int par5) {
            this.func_178016_b(this.field_178029_b, par1, par2, par3);
            this.func_178016_b(this.field_178030_c, par1, par2, par3);
        }

        private void func_178016_b(Gui par0, int par1, int par2, int par3) {
            if (par0 != null && par0 instanceof GuiButton) {
                this.func_178019_b((GuiButton)par0, par1, par2, par3);
            }
        }

        private void func_178019_b(GuiButton par0, int par1, int par2, int par3) {
            par0.mouseReleased(par1, par2);
        }
    }

    public static class GuiLabelEntry extends GuiPageButtonList.GuiListEntry {
        public GuiLabelEntry(int par0, String par1, boolean par2) {
            super(par0, par1, par2);
        }
    }

    public static class GuiListEntry {
        private final int field_178939_a;
        private final String field_178937_b;
        private final boolean field_178938_c;

        public GuiListEntry(int par0, String par1, boolean par2) {
            this.field_178939_a = par0;
            this.field_178937_b = par1;
            this.field_178938_c = par2;
        }

        public int func_178935_b() {
            return this.field_178939_a;
        }

        public String func_178936_c() {
            return this.field_178937_b;
        }

        public boolean func_178934_d() {
            return this.field_178938_c;
        }
    }

    public interface GuiResponder {
        void func_175321_a(int par0, boolean par1);

        void onTick(int par0, float par1);

        void func_175319_a(int par0, String par1);
    }

    public static class GuiSlideEntry extends GuiPageButtonList.GuiListEntry {
        private final GuiSlider.FormatHelper field_178949_a;
        private final float field_178947_b;
        private final float field_178948_c;
        private final float field_178946_d;

        public GuiSlideEntry(
            int par0, String par1, boolean par2, GuiSlider.FormatHelper par3, float par4, float par5, float par6
        ) {
            super(par0, par1, par2);
            this.field_178949_a = par3;
            this.field_178947_b = par4;
            this.field_178948_c = par5;
            this.field_178946_d = par6;
        }

        public GuiSlider.FormatHelper func_178945_a() {
            return this.field_178949_a;
        }

        public float func_178943_e() {
            return this.field_178947_b;
        }

        public float func_178944_f() {
            return this.field_178948_c;
        }

        public float func_178942_g() {
            return this.field_178946_d;
        }
    }
}
