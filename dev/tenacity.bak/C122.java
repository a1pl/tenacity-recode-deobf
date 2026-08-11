package dev.tenacity;

import java.util.ArrayList;
import java.util.List;

public class C122 extends C67 {
    private final List<C179<String, String>> f713 = new ArrayList<>();

    public C122() {
        this.setHeight(135.0F);
        this.f713.add(C179.of("CTRL+V", "Paste a combo or combo list anywhere on the screen to import it"));
        this.f713.add(C179.of("DELETE", "When an alt is selected, you can delete it by pressing the delete key"));
        this.f713.add(C179.of("CTRL+A", "Selects the entire alt list"));
        this.f713.add(C179.of("CTRL+C", "Copies the combos of the currently selected alts"));
        this.f713.add(C179.of("SHIFT+CLICK", "Allows you to select a specfic range of alts"));
        this.f713.add(C179.of("DOUBLE-CLICK", "Logs into the selected alt"));
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        super.drawScreen(par0, par1);
        tenacityBoldFont32.drawCenteredString(
            "Information", this.getX() + this.getWidth() / 2.0F, this.getY() + 3.0F, C132.applyOpacity(-1, 0.75F)
        );
        float var3 = this.getY() + tenacityBoldFont32.getHeight() + 8.0F;

        for (C179 var5 : this.f713) {
            tenacityBoldFont18.drawString(
                (String)var5.getFirst() + " -", this.getX() + 12.0F, var3, C132.applyOpacity(-1, 0.5F)
            );
            tenacityFont18.drawString(
                (String)var5.getSecond(),
                this.getX() + tenacityBoldFont18.getStringWidth((String)var5.getFirst() + " -") + 14.0F,
                var3,
                C132.applyOpacity(-1, 0.35F)
            );
            var3 += tenacityBoldFont18.getHeight() + 6;
        }

        String var9 = "Combos must be formatted in the following format: ";
        String var10 = "email:password";
        float var6 = tenacityFont18.getStringWidth(var9);
        float var7 = tenacityBoldFont18.getStringWidth(var10);
        float var8 = this.getX() + this.getWidth() / 2.0F - (var6 + var7) / 2.0F;
        tenacityFont18.drawString(var9, var8, var3 + 4.0F, C132.applyOpacity(-1, 0.5F));
        tenacityBoldFont18.drawString(var10, var8 + var6, var3 + 4.0F, C132.applyOpacity(-1, 0.5F));
        tenacityFont18.drawCenteredString(
            "Combo lists must have a new line seperating each combo",
            this.getX() + this.getWidth() / 2.0F,
            var3 + 16.0F,
            C132.applyOpacity(-1, 0.5F)
        );
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
