package net.optifine.player;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public class PlayerItemRenderer {
    private int attachTo = 0;
    private ModelRenderer modelRenderer = null;

    public PlayerItemRenderer(int par0, ModelRenderer par1) {
        this.attachTo = par0;
        this.modelRenderer = par1;
    }

    public ModelRenderer getModelRenderer() {
        return this.modelRenderer;
    }

    public void render(ModelBiped par0, float par1) {
        ModelRenderer var3 = PlayerItemModel.getAttachModel(par0, this.attachTo);
        if (var3 != null) {
            var3.postRender(par1);
        }

        this.modelRenderer.render(par1);
    }
}
