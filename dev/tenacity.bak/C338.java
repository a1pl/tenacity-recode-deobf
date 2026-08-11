package dev.tenacity;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;

public class C338 implements C389 {
    @Expose
    @SerializedName("x")
    private float xPos;
    @Expose
    @SerializedName("y")
    private float yPos;
    public float initialXVal;
    public float initialYVal;
    private float f2132;
    private float f2133;
    private float f2134;
    private float f2135;
    private boolean f2136;
    private float f2137;
    private float f2138;
    @Expose
    @SerializedName("name")
    private String name;
    private final C73 f2139;
    public C148 hoverAnimation = new C326(250, 1.0, C155.BACKWARDS);
    private String f2140;

    public C338(C73 par0, String par1, float par2, float par3) {
        this.f2139 = par0;
        this.name = par1;
        this.xPos = par2;
        this.yPos = par3;
        this.initialXVal = par2;
        this.initialYVal = par3;
    }

    public C73 getModule() {
        return this.f2139;
    }

    public String getName() {
        return this.name;
    }

    public float getWidth() {
        return this.f2137;
    }

    public void setWidth(float par0) {
        this.f2137 = par0;
    }

    public float getHeight() {
        return this.f2138;
    }

    public void setHeight(float par0) {
        this.f2138 = par0;
    }

    public float getX() {
        return this.xPos;
    }

    public void setX(float par0) {
        this.xPos = par0;
    }

    public float getY() {
        return this.yPos;
    }

    public void setY(float par0) {
        this.yPos = par0;
    }

    public final void onDraw(int par0, int par1) {
        boolean var3 = C427.isHovering(this.xPos, this.yPos, this.f2137, this.f2138, par0, par1);
        if (this.f2136) {
            this.xPos = par0 - this.f2132;
            this.yPos = par1 - this.f2133;
        }

        this.hoverAnimation.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
        if (!this.hoverAnimation.isDone() || this.hoverAnimation.finished(C155.FORWARDS)) {
            C441.drawRoundOutline(
                this.xPos - 4.0F,
                this.yPos - 4.0F,
                this.f2137 + 8.0F,
                this.f2138 + 8.0F,
                10.0F,
                2.0F,
                C132.applyOpacity(Color.WHITE, 0.0F),
                C132.applyOpacity(Color.WHITE, this.hoverAnimation.getOutput().floatValue())
            );
        }
    }

    public final void onDrawArraylist(C460 par0, int par1, int par2) {
        ScaledResolution var4 = C335.getScaledResolution();
        List var5 = C361.INSTANCE.getModuleCollection().getArraylistModules(par0, par0.modules);
        String var6 = this.m2153(par0);
        this.f2137 = (float)C42.roundToHalf(par0.font.getStringWidth(var6) + 5.0F);
        this.f2138 = (float)C42.roundToHalf((par0.height.getValue() + 1.0) * var5.size());
        float var7 = par0.font.getStringWidth(var6);
        float var8 = var4.getScaledWidth() - (var7 + 8.0F + this.xPos);
        if (var4.getScaledWidth() - this.xPos <= var4.getScaledWidth() / 2.0F) {
            var8 += var7 - 2.0F;
        }

        boolean var9 = C427.isHovering(var8, this.yPos - 8.0F, this.f2137 + 20.0F, this.f2138 + 16.0F, par1, par2);
        if (this.f2136) {
            this.xPos = -(par1 - this.f2132);
            this.yPos = par2 - this.f2133;
        }

        this.hoverAnimation.setDirection(var9 ? C155.FORWARDS : C155.BACKWARDS);
        if (!this.hoverAnimation.isDone() || this.hoverAnimation.finished(C155.FORWARDS)) {
            C441.drawRoundOutline(
                var8,
                this.yPos - 8.0F,
                this.f2137 + 20.0F,
                this.f2138 + 16.0F,
                10.0F,
                2.0F,
                C132.applyOpacity(Color.BLACK, 0.0F * this.hoverAnimation.getOutput().floatValue()),
                C132.applyOpacity(Color.WHITE, this.hoverAnimation.getOutput().floatValue())
            );
        }
    }

    public final void onClick(int par0, int par1, int par2) {
        boolean var4 = C427.isHovering(this.xPos, this.yPos, this.f2137, this.f2138, par0, par1);
        if (par2 == 0 && var4) {
            this.f2136 = true;
            this.f2134 = this.xPos;
            this.f2135 = this.yPos;
            this.f2132 = (int)(par0 - this.xPos);
            this.f2133 = (int)(par1 - this.yPos);
        }
    }

    public final void onClickArraylist(C460 par0, int par1, int par2, int par3) {
        ScaledResolution var5 = C335.getScaledResolution();
        String var6 = this.m2153(par0);
        float var7 = par0.font.getStringWidth(var6);
        float var8 = var5.getScaledWidth() - (var7 + 8.0F + this.xPos);
        if (var5.getScaledWidth() - this.xPos <= var5.getScaledWidth() / 2.0F) {
            var8 += var7 - 2.0F;
        }

        boolean var9 = C427.isHovering(var8, this.yPos - 8.0F, this.f2137 + 20.0F, this.f2138 + 16.0F, par1, par2);
        if (par3 == 0 && var9) {
            this.f2136 = true;
            this.f2134 = this.xPos;
            this.f2135 = this.yPos;
            this.f2132 = (int)(par1 + this.xPos);
            this.f2133 = (int)(par2 - this.yPos);
        }
    }

    public final void onRelease(int par0) {
        if (par0 == 0 && this.f2136) {
            this.f2136 = false;
            if (this.xPos != this.f2134 || this.yPos != this.f2135) {
                C323.markDirty();
            }
        }
    }

    private String m2153(C460 par0) {
        return par0.longest;
    }
}
