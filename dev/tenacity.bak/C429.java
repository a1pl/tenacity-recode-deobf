package dev.tenacity;

import java.awt.Color;
import org.lwjgl.input.Keyboard;

public class C429 extends C114<C371> {
    private boolean f2662;
    private final C148 f2663 = new C326(250, 1.0, C155.BACKWARDS);
    private final C148 f2664 = new C326(250, 1.0, C155.BACKWARDS);

    public C429(C371 par0) {
        super(par0);
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (this.f2662) {
            if (par1 != 57 && par1 != 1 && par1 != 211) {
                this.getSetting().setCode(par1);
            } else {
                this.getSetting().setCode(0);
            }

            this.typing = false;
            this.f2662 = false;
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.f2663.setDirection(this.f2662 ? C155.FORWARDS : C155.BACKWARDS);
        String var3 = Keyboard.getKeyName(this.getSetting().getCode());
        float var4 = tenacityFont16.getStringWidth("Bind: §l" + var3);
        float var5 = this.x + this.width / 2.0F - var4 / 2.0F;
        float var6 = this.y + tenacityFont16.getMiddleOfBox(this.height);
        boolean var7 = C427.isHovering(
            var5 - 3.0F, var6 - 2.0F, var4 + 6.0F, tenacityFont16.getHeight() + 4, par0, par1
        );
        this.f2664.setDirection(var7 ? C155.FORWARDS : C155.BACKWARDS);
        Color var8 = C132.brighter(this.settingRectColor, 0.7F - 0.25F * this.f2664.getOutput().floatValue());
        C441.drawRound(var5 - 3.0F, var6 - 2.0F, var4 + 6.0F, tenacityFont16.getHeight() + 4, 4.0F, var8);
        tenacityFont16.drawCenteredString(
            "Bind: §l" + var3,
            this.x + this.width / 2.0F,
            this.y + tenacityFont16.getMiddleOfBox(this.height),
            this.textColor
        );
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        String var4 = Keyboard.getKeyName(this.getSetting().getCode());
        String var5 = "§fBind: §r" + var4;
        float var6 = tenacityFont18.getStringWidth(var5);
        float var7 = this.x + this.width / 2.0F - var6 / 2.0F;
        float var8 = this.y + tenacityFont18.getMiddleOfBox(this.height);
        float var9 = tenacityFont18.getHeight() + 4;
        boolean var10 = C427.isHovering(
            var7 - 3.0F, var8 - 2.0F, var6 + 6.0F, tenacityFont18.getHeight() + 4, par0, par1
        );
        if (this.isClickable(var8 + var9) && var10 && par2 == 0) {
            this.f2662 = true;
            this.typing = true;
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
