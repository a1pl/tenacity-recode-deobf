package dev.tenacity.module.impl.display;


import dev.tenacity.ui.clickguis.OldTenacityClickGui;
import dev.tenacity.ui.clickguis.compact.CompactClickgui;
import dev.tenacity.ui.clickguis.dropdown.DropdownClickGUI;
import dev.tenacity.ui.clickguis.modern.ModernClickGui;
import dev.tenacity.module.Category;
import dev.tenacity.utils.render.Theme;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
public class ClickGUIMod extends Module {
    public static final ModeSetting clickguiMode = new ModeSetting(
        "ClickGui", "Tenacity", "Tenacity", "OldTenacity", "Modern", "Compact"
    );
    public static final ModeSetting scrollMode = new ModeSetting("Scroll Mode", "Screen Height", "Screen Height", "Value");
    public static final BooleanSetting gradient = new BooleanSetting("Gradient", false);
    public static final BooleanSetting outlineAccent = new BooleanSetting("Outline Accent", true);
    public static final BooleanSetting transparent = new BooleanSetting("Transparent", false);
    public static final BooleanSetting walk = new BooleanSetting("Allow Movement", true);
    public static final NumberSetting clickHeight = new NumberSetting("Tab Height", 250.0, 500.0, 100.0, 1.0);
    public static final BooleanSetting rescale = new BooleanSetting("Rescale GUI", true);
    public static final DropdownClickGUI dropdownClickGui = new DropdownClickGUI();
    public static final ModernClickGui modernClickGui = new ModernClickGui();
    public static final CompactClickgui compactClickgui = new CompactClickgui();
    public static final OldTenacityClickGui oldTenacityClickGui = new OldTenacityClickGui();
    private int f2899 = 0;
    private Category f2900 = Category.COMBAT;
    public static int prevGuiScale;

    public ClickGUIMod() {
        super("ClickGUI", Category.RENDER, "Displays modules");
        clickHeight.addParent(scrollMode, par0 -> par0.is("Value"));
        gradient.addParent(
            clickguiMode,
            par0 -> (par0.is("Tenacity") || par0.is("OldTenacity")) && !Theme.getCurrentTheme().isGradient()
        );
        transparent.addParent(clickguiMode, par0 -> par0.is("Tenacity") || par0.is("OldTenacity"));
        outlineAccent.addParent(clickguiMode, par0 -> par0.is("Tenacity") || par0.is("OldTenacity"));
        scrollMode.addParent(clickguiMode, par0 -> par0.is("Tenacity") || par0.is("OldTenacity"));
        this.addSettings(clickguiMode, scrollMode, outlineAccent, gradient, transparent, walk, clickHeight, rescale);
        this.setKey(54);
    }

    @Override
    public void toggle() {
        this.onEnable();
    }

    @Override
    public void onEnable() {
        if (rescale.isEnabled()) {
            prevGuiScale = mc.gameSettings.guiScale;
            mc.gameSettings.guiScale = 2;
        }

        switch (clickguiMode.getMode()) {
            case "Tenacity":
                mc.displayGuiScreen(dropdownClickGui);
                break;
            case "OldTenacity":
                mc.displayGuiScreen(oldTenacityClickGui);
                break;
            case "Modern":
                mc.displayGuiScreen(modernClickGui);
                break;
            case "Compact":
                mc.displayGuiScreen(compactClickgui);
        }
    }

    public int getActiveCategoryy() {
        return this.f2899;
    }

    public Category getActiveCategory() {
        return this.f2900;
    }

    public void setActiveCategory(int par0) {
        this.f2899 = par0;
    }

    public void setActiveCategory(Category par0) {
        this.f2900 = par0;
    }
}
