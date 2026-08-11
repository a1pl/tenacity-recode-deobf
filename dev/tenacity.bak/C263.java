package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.ResourceLocation;

public class C263 implements C294 {
    private C148 f1585;
    private final String f1586;
    public final String name;
    public float x;
    public float y;
    public float iconAdjustY;
    public Color color;
    public float width;
    public float height;
    public Runnable clickAction;

    public C263(String par0, String par1) {
        this.f1586 = par0;
        this.name = par1;
    }

    public C263(String par0) {
        this.f1586 = null;
        this.name = par0;
    }

    @Override
    public void initGui() {
        this.f1585 = new C326(250, 1.0);
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.f1585
            .setDirection(
                C427.isHovering(this.x, this.y, this.width, this.height, par0, par1) ? C155.FORWARDS : C155.BACKWARDS
            );
        C441.drawRound(
            this.x - 69.0F, this.y, this.width + 69.0F, this.height, 6.0F, C132.applyOpacity(Color.BLACK, 0.2F)
        );
        C441.drawRound(
            this.x - 10.0F,
            this.y,
            (this.width + 10.0F) * this.f1585.getOutput().floatValue(),
            this.height,
            6.0F,
            C132.applyOpacity(this.color, 0.5F)
        );
        Gui.drawRect2(
            this.x,
            this.y,
            3.0,
            this.height,
            C132.applyOpacity(this.color, this.f1585.getOutput().floatValue()).getRGB()
        );
        float var3 = this.y + tenacityBoldFont40.getMiddleOfBox(this.height);
        tenacityBoldFont40.drawString(
            this.name, this.x + 60.0F, this.y + tenacityBoldFont40.getMiddleOfBox(this.height), -1
        );
        if (this.f1586 != null) {
            C150.iconFont40.drawString(this.f1586, this.x + 20.0F, var3 + this.iconAdjustY, -1);
        } else {
            float var4 = 19.0F;
            float var5 = 13.5F;
            C261.startBlend();
            mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/MainMenu/discord.png"));
            Gui.drawModalRectWithCustomSizedTexture(
                this.x + 20.0F, var3 + this.iconAdjustY, 0.0F, 0.0F, var4, var5, var4, var5
            );
            C261.endBlend();
        }
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        if (par2 == 0 && C427.isHovering(this.x, this.y, this.width, this.height, par0, par1)) {
            this.clickAction.run();
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
