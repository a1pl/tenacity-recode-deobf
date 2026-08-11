package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

public class C229 implements C294 {
    public final C73 module;
    private int f1353;
    private final C148 f1354 = new C75(300, 1.0);
    private final C148 f1355 = new C15(400, 1.0, C155.BACKWARDS);
    private final C148 f1356 = new C326(200, 1.0, C155.BACKWARDS);
    private final C148 f1357 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    public final C24 tooltipObject = new C24();
    private final C313 f1358 = new C313();
    private boolean f1359;
    public float x;
    public float y;
    public float width;
    public float height;
    public float panelLimitY;
    public float alpha;
    private double f1360 = 1.0;
    private final List<C114> f1361;
    private double f1362;

    public C229(C73 par0) {
        this.module = par0;
        this.f1361 = new ArrayList<>();

        for (C41 var3 : par0.getSettingsList()) {
            if (var3 instanceof C371) {
                this.f1361.add(new C429((C371)var3));
            }

            if (var3 instanceof C297) {
                this.f1361.add(new C90((C297)var3));
            }

            if (var3 instanceof C53) {
                this.f1361.add(new C468((C53)var3));
            }

            if (var3 instanceof C61) {
                this.f1361.add(new C264((C61)var3));
            }

            if (var3 instanceof C216) {
                this.f1361.add(new C447((C216)var3));
            }

            if (var3 instanceof C469) {
                this.f1361.add(new C54((C469)var3));
            }

            if (var3 instanceof C97) {
                this.f1361.add(new C85((C97)var3));
            }
        }
    }

    @Override
    public void initGui() {
        this.f1357.setDirection(C155.BACKWARDS);
        this.f1354.setDirection(C155.BACKWARDS);
        if (this.f1361 != null) {
            this.f1361.forEach(C294::initGui);
        }
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (this.module.isExpanded()) {
            for (C114 var4 : this.f1361) {
                if (!var4.getSetting().cannotBeShown()) {
                    var4.keyTyped(par0, par1);
                }
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.f1354.setDirection(this.module.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
        this.f1357.setDirection(this.module.isExpanded() ? C155.FORWARDS : C155.BACKWARDS);
        boolean var3 = C427.isHovering(this.x, this.y, this.width, this.height, par0, par1);
        this.f1355.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
        this.f1355.setDuration(var3 ? 250 : 400);
        boolean var4 = C427.isHovering(
            this.x + 5.0F,
            this.y + tenacityFont18.getMiddleOfBox(this.height),
            tenacityFont18.getStringWidth(this.module.getName()),
            tenacityFont18.getHeight(),
            par0,
            par1
        );
        this.tooltipObject.setTip(this.module.getDescription());
        this.tooltipObject.setHovering(var4);
        C432 var5 = C432.getCurrentTheme();
        C179 var6 = var5.getColors()
            .apply(
                (par0x, par1x) -> C179.of(C132.applyOpacity(par0x, this.alpha), C132.applyOpacity(par1x, this.alpha))
            );
        Color var7 = new Color(35, 37, 43, (int)(255.0F * this.alpha));
        Color var8 = C132.applyOpacity(Color.WHITE, this.alpha);
        float var9 = 0.5F;
        Color var10 = C132.applyOpacity(var8, var9 + 0.4F * this.f1354.getOutput().floatValue());
        if (this.module.isEnabled() || !this.f1354.isDone()) {
            Color var11 = (Color)var6.getSecond();
            if (C226.gradient) {
                var11 = C132.interpolateColorC(
                    C132.applyOpacity(Color.BLACK, 0.15F),
                    C132.applyOpacity(Color.WHITE, 0.12F),
                    this.f1355.getOutput().floatValue()
                );
            }

            var7 = C132.interpolateColorC(var7, var11, this.f1354.getOutput().floatValue());
        }

        C335.resetColor();
        Gui.drawRect2(
            this.x,
            this.y,
            this.width,
            this.height,
            C132.interpolateColor(var7, C132.brighter(var7, 0.8F), this.f1355.getOutput().floatValue())
        );
        C335.resetColor();
        tenacityFont18.drawString(
            (this.module.isEnabled() ? "§l" : "") + this.module.getName(),
            this.x + 5.0F,
            this.y + tenacityFont18.getMiddleOfBox(this.height),
            var10
        );
        Color var19 = C132.tripleColor(32, this.alpha);
        float var12 = this.x + this.width - 12.0F;
        if (this.f1361.size() > 0) {
            float var13 = this.y + iconFont20.getMiddleOfBox(this.height) + 1.0F;
            C335.rotateStart(
                var12,
                var13,
                iconFont20.getStringWidth("z"),
                iconFont20.getHeight(),
                180.0F * this.f1357.getOutput().floatValue()
            );
            iconFont20.drawString("z", var12, var13, C132.applyOpacity(var8, 0.5F));
            C335.rotateEnd();
        }

        double var20 = this.f1362 * this.f1357.getOutput();
        this.f1362 = 0.0;
        if (this.module.isExpanded() || !this.f1357.isDone()) {
            float var15 = 16.0F;
            Gui.drawRect2(this.x, this.y + this.height, this.width, (float)(var20 * var15), var19.getRGB());
            if (!this.f1357.isDone()) {
                C335.scissorStart(this.x, this.y + this.height, this.width, var20 * var15);
            }

            this.f1359 = false;

            for (C114 var17 : this.f1361) {
                if (!var17.getSetting().cannotBeShown()) {
                    var17.panelLimitY = this.panelLimitY;
                    var17.settingRectColor = var19;
                    var17.textColor = var8;
                    var17.clientColors = var6;
                    var17.alpha = this.alpha;
                    var17.x = this.x;
                    var17.y = (float)(this.y + this.height + this.f1362 * var15);
                    var17.width = this.width;
                    var17.typing = this.f1359;
                    if (var17 instanceof C468) {
                        C468 var18 = (C468)var17;
                        var18.realHeight = var15 * var18.normalCount;
                    }

                    if (var17 instanceof C447) {
                        C447 var21 = (C447)var17;
                        var21.realHeight = var15 * var21.normalCount;
                    }

                    if (var17 instanceof C85) {
                        C85 var22 = (C85)var17;
                        var22.realHeight = var15;
                    }

                    var17.height = var15 * var17.countSize;
                    var17.drawScreen(par0, par1);
                    if (var17.typing) {
                        this.f1359 = true;
                    }

                    this.f1362 = this.f1362 + var17.countSize;
                }
            }

            if (!this.f1357.isDone() || GL11.glIsEnabled(3089)) {
                C335.scissorEnd();
            }
        }

        this.f1360 = var20;
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = this.isClickable(this.y, this.panelLimitY)
            && C427.isHovering(this.x, this.y, this.width, this.height, par0, par1);
        if (this.module.isExpanded() && this.f1357.finished(C155.FORWARDS)) {
            for (C114 var6 : this.f1361) {
                if (!var6.getSetting().cannotBeShown()) {
                    var6.mouseClicked(par0, par1, par2);
                }
            }
        }

        if (var4) {
            switch (par2) {
                case 0:
                    this.f1354.setDirection(!this.module.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
                    this.module.toggleSilent();
                    break;
                case 1:
                    this.module.setExpanded(!this.module.isExpanded());
            }
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        if (this.module.isExpanded()) {
            for (C114 var5 : this.f1361) {
                if (!var5.getSetting().cannotBeShown()) {
                    var5.mouseReleased(par0, par1, par2);
                }
            }
        }
    }

    public boolean isClickable(float par0, float par1) {
        return par0 > par1 && par0 < par1 + C73.allowedClickGuiHeight;
    }

    public int getSearchScore() {
        return this.f1353;
    }

    public void setSearchScore(int par0) {
        this.f1353 = par0;
    }

    public boolean isTyping() {
        return this.f1359;
    }

    public double getSettingSize() {
        return this.f1360;
    }
}
