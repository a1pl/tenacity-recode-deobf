package dev.tenacity.utils.font;

import java.awt.Color;

public interface AbstractFontRenderer {
    float getStringWidth(String par0);

    int drawStringWithShadow(String par0, float par1, float par2, int par3);

    void drawStringWithShadow(String par0, float par1, float par2, Color par3);

    int drawCenteredString(String par0, float par1, float par2, int par3);

    void drawCenteredString(String par0, float par1, float par2, Color par3);

    String trimStringToWidth(String par0, int par1);

    String trimStringToWidth(String par0, int par1, boolean par2);

    int drawString(String par0, float par1, float par2, int par3, boolean par4);

    void drawString(String par0, float par1, float par2, Color par3);

    int drawString(String par0, float par1, float par2, int par3);

    float getMiddleOfBox(float par0);

    int getHeight();
}
