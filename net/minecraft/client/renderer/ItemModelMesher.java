package net.minecraft.client.renderer;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.CustomItems;

public class ItemModelMesher {
    private final Map<Integer, ModelResourceLocation> simpleShapes = Maps.newHashMap();
    private final Map<Integer, IBakedModel> simpleShapesCache = Maps.newHashMap();
    private final Map<Item, ItemMeshDefinition> shapers = Maps.newHashMap();
    private final ModelManager modelManager;

    public ItemModelMesher(ModelManager par0) {
        this.modelManager = par0;
    }

    public TextureAtlasSprite getParticleIcon(Item par0) {
        return this.getParticleIcon(par0, 0);
    }

    public TextureAtlasSprite getParticleIcon(Item par0, int par1) {
        return this.getItemModel(new ItemStack(par0, 1, par1)).getParticleTexture();
    }

    public IBakedModel getItemModel(ItemStack par0) {
        Item var2 = par0.getItem();
        IBakedModel var3 = this.getItemModel(var2, this.getMetadata(par0));
        if (var3 == null) {
            ItemMeshDefinition var4 = this.shapers.get(var2);
            if (var4 != null) {
                var3 = this.modelManager.getModel(var4.getModelLocation(par0));
            }
        }

        if (var3 == null) {
            var3 = this.modelManager.getMissingModel();
        }

        if (Config.isCustomItems()) {
            var3 = CustomItems.getCustomItemModel(par0, var3, (ResourceLocation)null, true);
        }

        return var3;
    }

    protected int getMetadata(ItemStack par0) {
        return par0.isItemStackDamageable() ? 0 : par0.getMetadata();
    }

    protected IBakedModel getItemModel(Item par0, int par1) {
        return this.simpleShapesCache.get(this.getIndex(par0, par1));
    }

    private int getIndex(Item par0, int par1) {
        return Item.getIdFromItem(par0) << 16 | par1;
    }

    public void register(Item par0, int par1, ModelResourceLocation par2) {
        this.simpleShapes.put(this.getIndex(par0, par1), par2);
        this.simpleShapesCache.put(this.getIndex(par0, par1), this.modelManager.getModel(par2));
    }

    public void register(Item par0, ItemMeshDefinition par1) {
        this.shapers.put(par0, par1);
    }

    public ModelManager getModelManager() {
        return this.modelManager;
    }

    public void rebuildCache() {
        this.simpleShapesCache.clear();

        for (Entry var2 : this.simpleShapes.entrySet()) {
            this.simpleShapesCache
                .put((Integer)var2.getKey(), this.modelManager.getModel((ModelResourceLocation)var2.getValue()));
        }
    }
}
