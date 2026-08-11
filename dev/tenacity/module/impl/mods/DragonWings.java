package dev.tenacity.module.impl.mods;


import dev.tenacity.utils.client.addons.vector.Vector3d;
import dev.tenacity.module.Category;
import dev.tenacity.module.impl.mods.wings.WingModel;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;

public class DragonWings extends Module {
    private final NumberSetting f3030 = new NumberSetting("Scale", 1.0, 1.25, 0.75, 0.25);
    private final ColorSetting f3031 = new ColorSetting("Color", Color.WHITE);
    private final WingModel f3032 = new WingModel();

    public DragonWings() {
        super("DragonWings", Category.RENDER, "gives you dragon wings");
        this.addSettings(this.f3030, this.f3031);
    }

    @Override
    public void onRendererLivingEntityEvent(Vector3d par0) {
        if (par0.isPost() && par0.getEntity() == mc.thePlayer && !mc.thePlayer.isInvisible()) {
            this.f3032.renderWings(mc.thePlayer, par0.getPartialTicks(), this.f3030.getValue(), this.f3031.getColor());
        }
    }
}
