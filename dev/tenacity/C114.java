package dev.tenacity;


import dev.tenacity.ui.Screen;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.utils.misc.HoveringUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import java.awt.Color;

public abstract class C114<T extends Setting> implements Screen {
    private final T f672;
    public float x;
    public float y;
    public float width;
    public float height;
    public float alpha;
    public boolean typing;
    public float panelLimitY;
    public Pair<Color, Color> clientColors;
    public Color settingRectColor;
    public Color textColor;
    public float countSize = 1.0F;

    public C114(T par0) {
        this.f672 = (T)par0;
    }

    public boolean isHoveringBox(int par0, int par1) {
        return HoveringUtil.isHovering(this.x, this.y, this.width, this.height, par0, par1);
    }

    public boolean isClickable(float par0) {
        return par0 > this.panelLimitY && par0 < this.panelLimitY + 17.0F + Module.allowedClickGuiHeight;
    }

    public T getSetting() {
        return this.f672;
    }
}
