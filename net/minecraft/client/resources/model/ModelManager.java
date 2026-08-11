package net.minecraft.client.resources.model;

import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.IRegistry;
import net.minecraft.util.RegistrySimple;

public class ModelManager implements IResourceManagerReloadListener {
    private IRegistry<ModelResourceLocation, IBakedModel> modelRegistry;
    private final TextureMap texMap;
    private final BlockModelShapes modelProvider;
    private IBakedModel defaultModel;

    public ModelManager(TextureMap par0) {
        this.texMap = par0;
        this.modelProvider = new BlockModelShapes(this);
    }

    @Override
    public void onResourceManagerReload(IResourceManager par0) {
        ModelBakery var2 = new ModelBakery(par0, this.texMap, this.modelProvider);
        this.modelRegistry = var2.setupModelRegistry();
        this.defaultModel = this.modelRegistry.getObject(ModelBakery.MODEL_MISSING);
        this.modelProvider.reloadModels();

        try {
            ModelDeduplicator var3 = new ModelDeduplicator();
            var3.deduplicateRegistry((RegistrySimple<ModelResourceLocation, IBakedModel>)this.modelRegistry);
        } catch (Exception var4) {
        }
    }

    public IBakedModel getModel(ModelResourceLocation par0) {
        if (par0 == null) {
            return this.defaultModel;
        }

        IBakedModel var2 = this.modelRegistry.getObject(par0);
        return var2 == null ? this.defaultModel : var2;
    }

    public IBakedModel getMissingModel() {
        return this.defaultModel;
    }

    public TextureMap getTextureMap() {
        return this.texMap;
    }

    public BlockModelShapes getBlockModelShapes() {
        return this.modelProvider;
    }
}
