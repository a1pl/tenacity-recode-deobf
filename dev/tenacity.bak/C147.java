package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;

public class C147 implements C294 {
    private int f872;
    public final C73 module;
    private final C148 f873 = new C326(150, 1.0);
    private final C105 f874;
    public float x;
    public float y;
    public float width;
    public float height;
    public float rectHeight;
    public float rectWidth;
    public C73 binding;
    public boolean typing;
    public final C24 tooltipObject = new C24();
    private final C313 f875 = new C313();

    public C147(C73 par0) {
        this.module = par0;
        this.f874 = new C105(par0);
    }

    @Override
    public void initGui() {
        this.f874.initGui();
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (this.binding != null) {
            if (par1 != 57 && par1 != 1 && par1 != 211) {
                this.binding.getKeybind().setCode(par1);
            } else {
                this.binding.getKeybind().setCode(0);
            }

            this.binding = null;
        } else {
            this.f874.keyTyped(par0, par1);
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.typing = false;
        Gui.drawRect2(this.x, this.y, this.rectWidth, 20.0, new Color(39, 39, 39).getRGB());
        C298 var3 = C361.INSTANCE.getModuleCollection().getModule(C298.class);
        C179 var4 = C298.getClientColors();
        Color var5 = (Color)var4.getFirst();
        if (this.binding != null && !this.typing) {
            this.typing = true;
        }

        tenacityBoldFont20.drawString(
            this.module.getName(), this.x + 5.0F, this.y + tenacityBoldFont20.getMiddleOfBox(20.0F), -1
        );
        C371 var6 = this.module.getKeybind();
        float var7 = tenacityFont14.getStringWidth(Keyboard.getKeyName(var6.getCode())) + 4.0F;
        boolean var8 = C427.isHovering(
            this.x + tenacityFont20.getStringWidth(this.module.getName()) + 13.0F,
            this.y + 6.0F,
            var7,
            8.0F,
            par0,
            par1
        );
        boolean var9 = C427.isHovering(this.x, this.y, this.width, 20.0F, par0, par1);
        if (!var9) {
            this.f875.reset();
        }

        this.tooltipObject.setTip(this.module.getDescription());
        this.tooltipObject.setRound(false);
        this.tooltipObject.setHovering(this.f875.hasTimeElapsed(900L));
        Color var10 = new Color(64, 68, 75);
        Gui.drawRect2(
            this.x + tenacityFont20.getStringWidth(this.module.getName()) + 13.0F,
            this.y + 6.0F,
            tenacityFont14.getStringWidth(Keyboard.getKeyName(var6.getCode())) + 4.0F,
            8.0,
            var8 ? var10.brighter().getRGB() : var10.getRGB()
        );
        tenacityFont14.drawCenteredString(
            Keyboard.getKeyName(var6.getCode()),
            this.x + tenacityFont20.getStringWidth(this.module.getName()) + 13.0F + var7 / 2.0F,
            this.y + 8.0F,
            -1
        );
        Gui.drawRect2(this.x, this.y + 20.0F, this.rectWidth, this.rectHeight, new Color(35, 35, 35).getRGB());
        this.f873.setDirection(this.module.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
        float var11 = this.f873.getOutput().floatValue();
        C335.drawGoodCircle(
            this.x + this.rectWidth - 10.0F,
            this.y + 10.0F,
            4.0F,
            C132.interpolateColor(new Color(64, 68, 75), var5, var11)
        );
        GlStateManager.pushMatrix();
        GlStateManager.translate(3.5F, 2.0F, 0.0F);
        GlStateManager.scale(var11, var11, var11);
        GlStateManager.translate(-3.5F, -2.0F, 0.0F);
        C150.iconFont16
            .drawString(
                "o",
                (this.x + this.rectWidth - 13.5F) / var11,
                (this.y + 8.0F) / var11,
                C132.interpolateColor(new Color(45, 45, 45), Color.WHITE, var11)
            );
        GlStateManager.scale(1.0F, 1.0F, 1.0F);
        GlStateManager.popMatrix();
        this.f874.x = this.x;
        this.f874.y = this.y + 20.0F;
        this.f874.actualColor = var5;
        this.f874.rectWidth = this.rectWidth;
        this.f874.drawScreen(par0, par1);
        if (!this.typing) {
            this.typing = this.f874.typing;
        }

        this.rectHeight = this.f874.size > 0.0F ? this.f874.size : 0.0F;
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        float var4 = tenacityFont14.getStringWidth(Keyboard.getKeyName(this.module.getKeybind().getCode())) + 4.0F;
        boolean var5 = C427.isHovering(
            this.x + tenacityFont20.getStringWidth(this.module.getName()) + 13.0F,
            this.y + 6.0F,
            var4,
            8.0F,
            par0,
            par1
        );
        if (!var5 && C427.isHovering(this.x, this.y, this.rectWidth, 20.0F, par0, par1)) {
            if (par2 == 0) {
                this.module.toggleSilent();
            }
        } else if (var5) {
            this.binding = this.module;
            return;
        }

        this.f874.mouseClicked(par0, par1, par2);
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        this.f874.mouseReleased(par0, par1, par2);
    }

    public int getSearchScore() {
        return this.f872;
    }

    public void setSearchScore(int par0) {
        this.f872 = par0;
    }
}
