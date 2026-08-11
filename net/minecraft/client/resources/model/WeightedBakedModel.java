package net.minecraft.client.resources.model;

import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandom;

public class WeightedBakedModel implements IBakedModel {
    private final int totalWeight;
    private final List<WeightedBakedModel.MyWeighedRandomItem> models;
    private final IBakedModel baseModel;

    public WeightedBakedModel(List<WeightedBakedModel.MyWeighedRandomItem> par0) {
        this.models = par0;
        this.totalWeight = WeightedRandom.getTotalWeight(par0);
        this.baseModel = ((WeightedBakedModel.MyWeighedRandomItem)par0.get(0)).model;
    }

    @Override
    public List<BakedQuad> getFaceQuads(EnumFacing par0) {
        return this.baseModel.getFaceQuads(par0);
    }

    @Override
    public List<BakedQuad> getGeneralQuads() {
        return this.baseModel.getGeneralQuads();
    }

    @Override
    public boolean isAmbientOcclusion() {
        return this.baseModel.isAmbientOcclusion();
    }

    @Override
    public boolean isGui3d() {
        return this.baseModel.isGui3d();
    }

    @Override
    public boolean isBuiltInRenderer() {
        return this.baseModel.isBuiltInRenderer();
    }

    @Override
    public TextureAtlasSprite getParticleTexture() {
        return this.baseModel.getParticleTexture();
    }

    @Override
    public ItemCameraTransforms getItemCameraTransforms() {
        return this.baseModel.getItemCameraTransforms();
    }

    public IBakedModel getAlternativeModel(long par0) {
        return WeightedRandom.getRandomItem(this.models, Math.abs((int)par0 >> 16) % this.totalWeight).model;
    }

    public static class Builder {
        private List<WeightedBakedModel.MyWeighedRandomItem> listItems = Lists.newArrayList();

        public WeightedBakedModel.Builder add(IBakedModel par0, int par1) {
            this.listItems.add(new WeightedBakedModel.MyWeighedRandomItem(par0, par1));
            return this;
        }

        public WeightedBakedModel build() {
            Collections.sort(this.listItems);
            return new WeightedBakedModel(this.listItems);
        }

        public IBakedModel first() {
            return this.listItems.get(0).model;
        }
    }

    static class MyWeighedRandomItem
        extends WeightedRandom.Item
        implements Comparable<WeightedBakedModel.MyWeighedRandomItem> {
        protected final IBakedModel model;

        public MyWeighedRandomItem(IBakedModel par0, int par1) {
            super(par1);
            this.model = par0;
        }

        public int compareTo(WeightedBakedModel.MyWeighedRandomItem par0) {
            return ComparisonChain.start()
                .compare(par0.itemWeight, this.itemWeight)
                .compare(this.getCountQuads(), par0.getCountQuads())
                .result();
        }

        protected int getCountQuads() {
            int var1 = this.model.getGeneralQuads().size();

            for (EnumFacing var5 : EnumFacing.values()) {
                var1 += this.model.getFaceQuads(var5).size();
            }

            return var1;
        }

        @Override
        public String toString() {
            return "MyWeighedRandomItem{weight=" + this.itemWeight + ", model=" + this.model + '}';
        }
    }
}
