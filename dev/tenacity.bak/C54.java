package dev.tenacity;

public class C54 extends C114<C469> {
    private final C62 f285 = new C62(tenacityFont16);
    boolean setDefaultText = false;

    public C54(C469 par0) {
        super(par0);
    }

    @Override
    public void initGui() {
        this.setDefaultText = false;
    }

    @Override
    public void keyTyped(char par0, int par1) {
        this.f285.keyTyped(par0, par1);
    }

    @Override
    public void drawScreen(int par0, int par1) {
        float var3 = this.x + 6.0F;
        float var4 = this.y + 12.0F;
        float var5 = this.width - 12.0F;
        float var6 = this.height - 16.0F;
        if (!this.setDefaultText) {
            this.f285.setText(this.getSetting().getString());
            this.f285.setCursorPositionZero();
            this.setDefaultText = true;
        }

        this.getSetting().setString(this.f285.getText());
        this.f285.setBackgroundText("Type here...");
        float var10003 = this.y + 3.0F;
        tenacityFont14.drawString(this.getSetting().name, var3, var10003, this.textColor);
        this.f285.setXPosition(var3);
        this.f285.setYPosition(var4);
        this.f285.setWidth(var5);
        this.f285.setHeight(var6);
        this.f285.setOutline(this.settingRectColor.brighter().brighter().brighter());
        this.f285.setFill(this.settingRectColor.brighter());
        this.f285.drawTextBox();
        if (!this.typing) {
            this.typing = this.f285.isFocused();
        }

        this.countSize = 2.0F;
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.f285.mouseClicked(par0, par1, par2);
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
