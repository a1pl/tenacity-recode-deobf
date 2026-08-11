package dev.tenacity;

import java.awt.Color;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class C447 extends C114<C216> {
    public float realHeight;
    public float normalCount;
    private final HashMap<C297, C179<C148, C148>> f2805 = new HashMap<>();
    private boolean f2806;
    private final List<C297> f2807;
    private float f2808 = 0.0F;

    public C447(C216 par0) {
        super(par0);
        this.f2807 = par0.getBoolSettings()
            .stream()
            .sorted(Comparator.comparingDouble(this::m2823))
            .collect(Collectors.toList());

        for (C297 var3 : this.f2807) {
            this.f2805.put(var3, C179.of(new C326(250, 1.0), new C326(250, 1.0)));
        }

        this.normalCount = 2.0F;
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        float var3 = 15.0F;
        float var4 = this.y + this.realHeight / 2.0F - var3 / 2.0F + 4.0F;
        float var5 = this.x + 6.0F;
        float var6 = this.width - 10.0F;
        float var7 = (float)this.f2807.stream().filter(C297::isEnabled).count();
        Color var8 = C132.interpolateColorC(
            this.settingRectColor.brighter().brighter(), this.clientColors.getSecond(), var7 / this.f2807.size()
        );
        Color var9 = this.settingRectColor.brighter();
        C441.drawRound(this.x + 5.0F, var4, this.width - 10.0F, var3 + this.f2808, 4.0F, var8);
        C441.drawRound(this.x + 6.0F, var4 + 1.0F, this.width - 12.0F, var3 - 2.0F + this.f2808, 3.0F, var9);
        float var10002 = this.x + 6.0F;
        float var10003 = this.y + 4.0F;
        tenacityFont14.drawString(this.getSetting().name, var10002, var10003, this.textColor);
        float var10 = 0.0F;
        float var11 = 2.0F;
        float var12 = 3.0F;
        float var13 = 3.0F;
        float var14 = var6 - 2.0F;

        for (C297 var16 : this.f2807) {
            float var17 = this.m2823(var16);
            float var18 = tenacityFont14.getHeight() + 4;
            if (var11 + var17 > var14) {
                var11 = 2.0F;
                var12 += var18 + var13;
                var10 += var12 + var18 + var13 - (var3 + var10);
            }

            float var19 = var5 + var11;
            float var20 = var4 + var12;
            boolean var21 = C427.isHovering(var19, var20, var17, var18, par0, par1);
            C148 var22 = this.f2805.get(var16).getFirst();
            C148 var23 = this.f2805.get(var16).getSecond();
            var22.setDirection(var21 ? C155.FORWARDS : C155.BACKWARDS);
            var23.setDirection(var16.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
            Color var24 = C132.interpolateColorC(
                this.settingRectColor.brighter().brighter(),
                this.clientColors.getSecond(),
                var23.getOutput().floatValue()
            );
            var24 = C132.interpolateColorC(var24, var24.brighter(), var22.getOutput().floatValue());
            C441.drawRound(var19, var20, var17, var18, 3.0F, var24);
            tenacityFont14.drawString(
                var16.name,
                var19 + 2.0F,
                var20 + 2.0F,
                C132.applyOpacity(this.textColor, 0.5F + 0.5F * var23.getOutput().floatValue())
            );
            var11 += var17 + var13;
        }

        this.f2808 = var10;
        float var25 = (var4 - this.y + var3 + var10 + 3.0F - this.realHeight) / (this.realHeight / this.normalCount);
        this.countSize = this.normalCount + var25;
    }

    private float m2823(C297 par0) {
        return (double)(tenacityFont14.getStringWidth(par0.name) + 4.0F);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        float var4 = 15.0F;
        float var5 = this.y + this.realHeight / 2.0F - var4 / 2.0F + 4.0F;
        float var6 = this.x + 6.0F;
        float var7 = this.width - 10.0F;
        float var8 = 2.0F;
        float var9 = 3.0F;
        float var10 = 3.0F;
        float var11 = var7 - 2.0F;

        for (C297 var13 : this.f2807) {
            float var14 = this.m2823(var13);
            float var15 = tenacityFont14.getHeight() + 4;
            if (var8 + var14 > var11) {
                var8 = 2.0F;
                var9 += var15 + var10;
            }

            float var16 = var6 + var8;
            float var17 = var5 + var9;
            boolean var18 = C427.isHovering(var16, var17, var14, var15, par0, par1);
            if (this.isClickable(var17 + var15) && var18 && par2 == 0) {
                var13.toggle();
            }

            var8 += var14 + var10;
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
