package dev.tenacity;

import java.awt.Color;
import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class C161 implements C294 {
    private float f940;
    private float f941;
    private float f942;
    private float f943;
    private float f944;
    private boolean f945 = false;
    private Color f946 = new Color(39, 39, 39);
    private String f947;
    private final Map<String, C148> f948;
    private final C459 f949 = new C459();

    public C161(String... par0) {
        this.f948 = Arrays.stream(par0).collect(Collectors.toMap(Function.identity(), par0x -> new C326(250, 1.0)));
        this.f947 = par0[0];
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        float var3 = this.f948.size() * this.f942;
        Color var4 = C132.applyOpacity(Color.WHITE, this.f944);
        this.f945 = C427.isHovering(this.f940, this.f941, var3, this.f943, par0, par1);
        C441.drawRound(this.f940, this.f941, var3, this.f943, 5.0F, C132.applyOpacity(this.f946, this.f944));
        Color var5 = C132.applyOpacity(C298.getClientColors().getFirst(), this.getAlpha());
        float var6 = this.f949.getOutput();
        C441.drawRound(this.f940 + var6, this.f941, this.f942, this.f943, 5.0F, var5);
        int var7 = 0;

        for (Entry var9 : this.f948.entrySet()) {
            float var10 = this.f940 + var7;
            boolean var11 = ((String)var9.getKey()).equals(this.f947);
            C148 var12 = (C148)var9.getValue();
            if (var11) {
                this.f949.animate(var7, 18);
            }

            boolean var13 = C165.isHovering(var10, this.f941, var3, this.f943, par0, par1);
            var12.setDirection(var13 ? C155.FORWARDS : C155.BACKWARDS);
            float var14 = 0.5F + 0.3F * var12.getOutput().floatValue();
            tenacityFont24.drawCenteredString(
                (String)var9.getKey(),
                this.f940 + this.f942 / 2.0F + var7,
                this.f941 + tenacityFont24.getMiddleOfBox(this.f943),
                C132.applyOpacity(var11 ? var4 : C132.applyOpacity(var4, var14), this.getAlpha())
            );
            var7 = (int)(var7 + this.f942);
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        int var4 = 0;

        for (Entry var6 : this.f948.entrySet()) {
            float var7 = this.f940 + var4;
            boolean var8 = C165.isHovering(var7, this.f941, this.f942, this.f943, par0, par1);
            if (var8) {
                this.f947 = (String)var6.getKey();
            }

            var4 = (int)(var4 + this.f942);
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public float getTotalWidth() {
        return this.f948.size() * this.f942;
    }

    public float getX() {
        return this.f940;
    }

    public float getY() {
        return this.f941;
    }

    public float getRectWidth() {
        return this.f942;
    }

    public float getRectHeight() {
        return this.f943;
    }

    public float getAlpha() {
        return this.f944;
    }

    public void setX(float par0) {
        this.f940 = par0;
    }

    public void setY(float par0) {
        this.f941 = par0;
    }

    public void setRectWidth(float par0) {
        this.f942 = par0;
    }

    public void setRectHeight(float par0) {
        this.f943 = par0;
    }

    public void setAlpha(float par0) {
        this.f944 = par0;
    }

    public boolean isHovering() {
        return this.f945;
    }

    public void setBackgroundColor(Color par0) {
        this.f946 = par0;
    }

    public String getCurrentButton() {
        return this.f947;
    }
}
