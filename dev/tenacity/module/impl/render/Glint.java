package dev.tenacity.module.impl.render;


import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.module.Category;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.awt.Color;

public class Glint extends Module {
    public final ModeSetting colorMode = new ModeSetting("Color Mode", "Sync", "Sync", "Custom");
    public final ColorSetting color = new ColorSetting("Color", Color.PINK);

    public Glint() {
        super("Glint", Category.RENDER, "Colors the enchantment glint");
        this.color.addParent(this.colorMode, par0 -> par0.is("Custom"));
        this.addSettings(this.colorMode, this.color);
    }

    public Color getColor() {
        Color var1 = Color.WHITE;
        switch (this.colorMode.getMode()) {
            case "Sync":
                Pair var4 = HUDMod.getClientColors();
                if (HUDMod.isRainbowTheme()) {
                    var1 = (Color)var4.getFirst();
                } else {
                    var1 = ColorUtil.interpolateColorsBackAndForth(
                        20, 1, (Color)var4.getFirst(), (Color)var4.getSecond(), false
                    );
                }
                break;
            case "Custom":
                var1 = this.color.getColor();
        }

        return var1;
    }
}
