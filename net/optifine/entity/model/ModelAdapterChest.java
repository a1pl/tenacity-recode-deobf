package net.optifine.entity.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityChestRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntityChest;
import net.optifine.reflect.Reflector;

public class ModelAdapterChest extends ModelAdapter {
    public ModelAdapterChest() {
        super(TileEntityChest.class, "chest", 0.0F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelChest();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelChest)) {
            return null;
        }

        ModelChest var3 = (ModelChest)par0;
        return par1.equals("lid")
            ? var3.chestLid
            : (par1.equals("base") ? var3.chestBelow : (par1.equals("knob") ? var3.chestKnob : null));
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"lid", "base", "knob"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.instance;
        TileEntitySpecialRenderer var4 = var3.getSpecialRendererByClass(TileEntityChest.class);
        if (!(var4 instanceof TileEntityChestRenderer)) {
            return null;
        }

        if (var4.getEntityClass() == null) {
            var4 = new TileEntityChestRenderer();
            var4.setRendererDispatcher(var3);
        }

        if (!Reflector.TileEntityChestRenderer_simpleChest.exists()) {
            Config.warn("Field not found: TileEntityChestRenderer.simpleChest");
            return null;
        } else {
            Reflector.setFieldValue(var4, Reflector.TileEntityChestRenderer_simpleChest, par0);
            return var4;
        }
    }
}
