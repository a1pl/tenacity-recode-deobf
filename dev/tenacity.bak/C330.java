package dev.tenacity;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.entity.EntityLivingBase;

public class C330 extends C480 {
    public Map<EntityLivingBase, C60> doxMap = new HashMap<>();
    public final C60 thePlayerDox = new C60(mc.thePlayer);
    private final C459 f2035 = new C459();

    public C330() {
        super("Auto-Dox");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        C60 var5 = this.doxMap.get(par3);
        if (var5 != null) {
            String var6 = var5.getState();
            C215 var7 = tahomaFont.boldSize(27);
            C215 var8 = tahomaFont.boldSize(16);
            C215 var9 = tahomaFont.size(12);
            C215 var10 = tahomaFont.boldSize(10);
            C215 var11 = tahomaFont.boldSize(14);
            this.setWidth(Math.max(160.0F, var7.getStringWidth(var6) + 40.0F + var8.getStringWidth("DRIVER LICENSE")));
            this.setHeight(80.0F);
            Color var12 = new Color(40, 40, 160, (int)(par2 * 255.0F));
            Color var13 = new Color(220, 75, 60, (int)(par2 * 255.0F));
            Color var14 = C132.applyOpacity(new Color(40, 40, 80), par2);
            C441.drawRound(
                par0, par1, this.getWidth(), this.getHeight(), 3.0F, C132.applyOpacity(new Color(212, 203, 178), par2)
            );
            Color var15 = new Color(255, 221, 0, (int)(par2 * 255.0F));
            Gui.drawRect2(par0 + 10.0F, par1 + 3.0F + var7.getHeight(), this.getWidth() - 25.0F, 0.5, var15.getRGB());
            Gui.drawRect2(par0 + 60.0F, par1 + 6.0F + var7.getHeight(), this.getWidth() - 75.0F, 0.5, var15.getRGB());
            C335.resetColor();
            var7.drawString(var6, par0 + 5.0F, par1 + 3.0F, var12);
            C335.resetColor();
            var9.drawString("USA", par0 + 5.0F + var7.getStringWidth(var6), par1 + 4.0F, var12);
            C335.resetColor();
            var8.drawString(
                "DRIVER LICENSE",
                par0 + this.getWidth() - (15.0F + var8.getStringWidth("DRIVER LICENSE")),
                par1 + 5.0F,
                var12
            );
            Gui.drawRect2(
                par0 + 5.0F,
                par1 + 5.0F + var7.getHeight(),
                45.0,
                this.getHeight() - (20 + var7.getHeight()),
                new Color(152, 210, 224, (int)(par2 * 255.0F)).getRGB()
            );
            float var16 = par0 + 53.0F;
            float var17 = par1 + 13.0F + var7.getHeight();
            var10.drawString("DL", var16, var17, var14);
            var8.drawString(var5.getLiscenseNumber(), var16 + 9.0F, var17 - 3.0F, var13);
            var10.drawString("EXP", var16, var17 + 9.0F, var14);
            C335.resetColor();
            var11.drawString(var5.getExpirationDate(), var16 + 11.0F, var17 + 7.0F, var13);
            var10.drawString("FN", var16, var17 + 17.5F, var14);
            C335.resetColor();
            var11.drawString(par3.getName(), var16 + 10.0F, var17 + 15.5F, var14);
            C335.resetColor();
            var10.drawString(var5.getTopAddress(), var16, var17 + 23.0F, var14);
            C335.resetColor();
            var10.drawString(var5.getBottomAddress(), var16, var17 + 28.0F, var14);
            C335.resetColor();
            var10.drawString("DOB", var16, var17 + 36.0F, var12);
            C335.resetColor();
            var11.drawString(var5.getDOB(), var16 + 12.0F, var17 + 34.0F, var13);
            var10.drawString(
                "CLASS C", par0 + this.getWidth() - (15.0F + var10.getStringWidth("CLASS C")), par1 + 28.0F, var14
            );
            C335.resetColor();
            var10.drawString(
                "SEX " + (var5.isMale() ? "M" : "F"),
                par0 + this.getWidth() - (15.0F + var10.getStringWidth("CLASS C")),
                par1 + 35.0F,
                var14
            );
            C335.resetColor();
            var10.drawString(
                "WGT 300 lb", par0 + this.getWidth() - (15.0F + var10.getStringWidth("CLASS C")), par1 + 42.0F, var14
            );
            C335.resetColor();
            float var18 = 45.0F;
            C417.initStencilToWrite();
            Gui.drawRect2(par0 + this.getWidth() - 45.0F, par1 + this.getHeight() - 30.0F, 22.0, 18.0, -1);
            Gui.drawRect2(
                par0 + 5.0F,
                par1 + 5.0F + var7.getHeight(),
                45.0,
                this.getHeight() - (20 + var7.getHeight()),
                new Color(152, 210, 224, (int)(par2 * 255.0F)).getRGB()
            );
            C417.readStencilBuffer(1);
            C335.resetColor();
            C0.renderLayers = false;
            C335.color(-1, par2);
            C261.startBlend();
            GuiInventory.drawEntityOnScreen(
                (int)(par0 + 5.0F + 22.5F),
                (int)(par1 + 5.0F + var7.getHeight() + 50.0F + var18),
                (int)var18,
                0.0F,
                0.0F,
                par3
            );
            Gui.drawRect2(
                par0 + this.getWidth() - 45.0F,
                par1 + this.getHeight() - 30.0F,
                20.0,
                18.0,
                new Color(150, 150, 150, (int)par2 * 120).getRGB()
            );
            C261.startBlend();
            C335.color(Color.GRAY.getRGB(), par2 * 0.5F);
            GuiInventory.drawEntityOnScreen(
                (int)(par0 + this.getWidth() - 35.0F), (int)(par1 + this.getHeight() + 8.0F), 18, 0.0F, 0.0F, par3
            );
            Gui.drawRect2(
                par0 + this.getWidth() - 45.0F,
                par1 + this.getHeight() - 30.0F,
                20.0,
                18.0,
                C132.tripleColor(150, par2).getRGB()
            );
            C0.renderLayers = true;
            C417.uninitStencilBuffer();
            float var19 = this.getWidth() - 10.0F;
            float var20 = (par3.getHealth() + par3.getAbsorptionAmount())
                / (par3.getMaxHealth() + par3.getAbsorptionAmount());
            float var21 = var19 * var20;
            this.f2035.animate(var21, 18);
            Gui.drawRect2(
                par0 + 5.0F, par1 + this.getHeight() - 9.0F, var19, 5.0, C132.applyOpacity(var14, 0.5F).getRGB()
            );
            Gui.drawRect2(par0 + 5.0F, par1 + this.getHeight() - 9.0F, this.f2035.getOutput(), 5.0, var12.getRGB());
        }
    }

    @Override
    public void renderEffects(float par0, float par1, float par2, boolean par3) {
        Color var5 = par3 ? new Color(212, 203, 178) : Color.BLACK;
        C441.drawRound(par0, par1, this.getWidth(), this.getHeight(), 3.0F, C132.applyOpacity(var5, par2));
    }
}
