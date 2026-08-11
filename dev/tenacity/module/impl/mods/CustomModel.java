package dev.tenacity.module.impl.mods;


import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.module.Category;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class CustomModel extends Module {
    public static final ResourceLocation amongusModel = new ResourceLocation("Tenacity/Models/amogus.png");
    public static final ResourceLocation rabbitModel = new ResourceLocation("Tenacity/Models/rabbit.png");
    public static boolean enabled = false;
    public static final ModeSetting model = new ModeSetting("Model", "Among Us", "Among Us", "Rabbit");
    private static final ModeSetting f2300 = new ModeSetting("Among Us Mode", "Random", "Random", "Sync", "Custom");
    private static final ColorSetting f2301 = new ColorSetting("Among Us Color", Color.RED);
    private static final Map<Object, Color> f2302 = new HashMap<>();

    public CustomModel() {
        super("Custom Model", Category.RENDER, "Renders an custom model on every player");
        f2300.addParent(model, par0 -> par0.is("Among Us"));
        f2301.addParent(f2300, par0 -> par0.is("Custom"));
        this.addSettings(model, f2300, f2301);
    }

    @Override
    public void onDisable() {
        super.onDisable();
        enabled = false;
    }

    @Override
    public void onEnable() {
        super.onEnable();
        f2302.clear();
        enabled = true;
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        f2302.clear();
    }

    public static Color getColor(Entity par0) {
        Color var1 = Color.WHITE;
        switch (f2300.getMode()) {
            case "Sync":
                Pair var4 = HUDMod.getClientColors();
                var1 = ColorUtil.interpolateColorsBackAndForth(15, 1, (Color)var4.getFirst(), (Color)var4.getSecond(), false);
                break;
            case "Random":
                if (f2302.containsKey(par0)) {
                    var1 = f2302.get(par0);
                } else {
                    var1 = ColorUtil.getRandomColor();
                    f2302.put(par0, var1);
                }
                break;
            case "Custom":
                var1 = f2301.getColor();
        }

        return var1;
    }

    public static double getYOffset() {
        switch (model.getMode()) {
            case "Among Us":
                return 0.25;
            default:
                return 0.0;
        }
    }
}
