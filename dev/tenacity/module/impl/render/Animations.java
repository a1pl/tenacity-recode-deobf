package dev.tenacity.module.impl.render;


import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
public final class Animations extends Module {
    public static final ModeSetting mode = new ModeSetting(
        "Mode",
        "Stella",
        "Stella",
        "Middle",
        "1.7",
        "Exhi",
        "Exhi 2",
        "Exhi 3",
        "Exhi 4",
        "Exhi 5",
        "Exhi 6",
        "Exhi 7",
        "Swing",
        "Shred",
        "Smooth",
        "Sigma",
        "Custom",
        "Leaked",
        "Smooth2",
        "Dortware",
        "Butter",
        "Swang",
        "Stab",
        "Slide",
        "Push",
        "Swong",
        "Old",
        "Forward",
        "Fathum"
    );
    public static final NumberSetting slowdown = new NumberSetting("Swing Slowdown", 1.0, 15.0, 1.0, 1.0);
    public static final BooleanSetting oldDamage = new BooleanSetting("Old Damage", false);
    public static final BooleanSetting smallSwing = new BooleanSetting("Small Swing", false);
    public static final BooleanSetting alwaysShow = new BooleanSetting("Always Shows", false);
    public static final NumberSetting x = new NumberSetting("X", 0.0, 50.0, -50.0, 1.0);
    public static final NumberSetting y = new NumberSetting("Y", 0.0, 50.0, -50.0, 1.0);
    public static final NumberSetting size = new NumberSetting("Size", 0.0, 50.0, -50.0, 1.0);

    public Animations() {
        super("Animations", Category.RENDER, "changes animations");
        this.addSettings(x, y, size, smallSwing, alwaysShow, mode, slowdown, oldDamage);
    }

    @Override
    public void onMotionEvent(Location par0) {
        this.setSuffix(mode.getMode());
    }
}
