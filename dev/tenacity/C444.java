package dev.tenacity;

import dev.tenacity.utils.Utils;
public abstract class C444 implements Utils {
    public float x;
    public float y;
    public float bigRecty;
    public boolean hovering;
    public float rectWidth;

    public abstract void initGui();

    public abstract void keyTyped(char par0, int par1);

    public abstract void drawScreen(int par0, int par1);

    public abstract void mouseClicked(int par0, int par1, int par2);

    public abstract void mouseReleased(int par0, int par1, int par2);
}
