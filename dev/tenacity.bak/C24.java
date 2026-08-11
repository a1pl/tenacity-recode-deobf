package dev.tenacity;

public class C24 implements C294 {
    private boolean f95 = false;
    private boolean f96 = true;
    private final C148 f97 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    private String f98;
    private String f99;
    private float f100 = 150.0F;
    private float f101 = 40.0F;

    public C24(String par0) {
        this.f98 = par0;
    }

    public C24() {
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.f97.setDirection(this.f95 ? C155.FORWARDS : C155.BACKWARDS);
        float var3 = par0 - 2;
        float var4 = par1 + 13;
        float var5 = this.f97.getOutput().floatValue();
        if (this.f98 != null && !this.f97.finished(C155.BACKWARDS)) {
            if (this.f98.contains("\n")) {
                C335.scissorStart(var3 - 1.5F, var4 - 1.5F, (this.f100 + 4.0F) * var5, this.f101 + 4.0F);
                C441.drawRound(
                    var3 - 0.75F, var4 - 0.75F, this.f100 + 1.5F, this.f101 + 1.5F, 3.0F, C132.tripleColor(45, var5)
                );
                C441.drawRound(var3, var4, this.f100, this.f101, 2.5F, C132.applyOpacity(C132.tripleColor(15), var5));
                C359 var6 = tenacityFont14.drawNewLineText(
                    this.f98, var3 + 2.0F, var4 + 2.0F, C132.applyOpacity(-1, var5), 3.0F
                );
                float var7 = 0.0F;
                if (this.f99 != null) {
                    var7 = tenacityFont14.drawWrappedText(
                        this.f99,
                        var3 + 2.0F,
                        var4 + 1.5F + (Float)var6.getSecond(),
                        C132.applyOpacity(-1, var5),
                        this.f100,
                        3.0F
                    );
                }

                C335.scissorEnd();
                if (this.f99 != null) {
                    this.f100 = Math.max(150.0F, (Float)var6.getFirst() + 4.0F);
                } else {
                    this.f100 = (Float)var6.getFirst() + 4.0F;
                }

                this.f101 = (Float)var6.getSecond() + var7;
            } else {
                this.f100 = tenacityFont14.getStringWidth(this.f98) + 4.0F;
                this.f101 = tenacityFont14.getHeight() + 2;
                C335.scissorStart(var3 - 1.5F, var4 - 1.5F, (this.f100 + 4.0F) * var5, this.f101 + 4.0F);
                if (this.f96) {
                    C441.drawRound(
                        var3 - 0.75F,
                        var4 - 0.75F,
                        this.f100 + 1.5F,
                        this.f101 + 1.5F,
                        3.0F,
                        C132.tripleColor(45, var5)
                    );
                    C441.drawRound(
                        var3, var4, this.f100, this.f101, 2.5F, C132.applyOpacity(C132.tripleColor(15), var5)
                    );
                } else {
                    C335.drawBorderedRect(
                        var3,
                        var4,
                        this.f100,
                        this.f101,
                        1.0F,
                        C132.tripleColor(15, var5).getRGB(),
                        C132.tripleColor(45, var5).getRGB()
                    );
                }

                tenacityFont14.drawCenteredString(
                    this.f98,
                    var3 + this.f100 / 2.0F,
                    var4 + tenacityFont14.getMiddleOfBox(this.f101),
                    C132.applyOpacity(-1, var5)
                );
                C335.scissorEnd();
            }
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public void setTip(String par0) {
        this.f98 = par0;
    }

    public void setAdditionalInformation(String par0) {
        this.f99 = par0;
    }

    public void setHovering(boolean par0) {
        this.f95 = par0;
    }

    public boolean isHovering() {
        return this.f95;
    }

    public void setRound(boolean par0) {
        this.f96 = par0;
    }

    public C148 getFadeInAnimation() {
        return this.f97;
    }
}
