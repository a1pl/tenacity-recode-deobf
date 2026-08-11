package dev.tenacity.ui;

import dev.tenacity.utils.Utils;
public interface Screen extends Utils {
    default void onDrag(int par0, int par1) {
    }

    void initGui();

    void keyTyped(char par0, int par1);

    void drawScreen(int par0, int par1);

    void mouseClicked(int par0, int par1, int par2);

    void mouseReleased(int par0, int par1, int par2);
}
