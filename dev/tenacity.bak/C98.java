package dev.tenacity;

import net.minecraft.util.ResourceLocation;

public class C98 implements C294 {
    public final String text;
    private C148 f596;
    public float x;
    public float y;
    public float width;
    public float height;
    public Runnable clickAction;
    private static final ResourceLocation f597 = new ResourceLocation("Tenacity/MainMenu/menu-rect.png");

    public C98(String par0) {
        this.text = par0;
    }

    @Override
    public void initGui() {
        this.f596 = new C326(200, 1.0);
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        boolean var3 = C427.isHovering(this.x, this.y, this.width, this.height, par0, par1);
        this.f596.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
        C335.color(-1);
        C335.drawImage(f597, this.x, this.y, this.width, this.height);
        tenacityFont22.drawCenteredString(
            this.text, this.x + this.width / 2.0F, this.y + tenacityFont22.getMiddleOfBox(this.height), -1
        );
    }

    public void drawOutline() {
        C335.drawImage(f597, this.x, this.y, this.width, this.height);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = C427.isHovering(this.x, this.y, this.width, this.height, par0, par1);
        if (var4) {
            this.clickAction.run();
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
