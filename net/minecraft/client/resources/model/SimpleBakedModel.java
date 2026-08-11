package net.minecraft.client.resources.model;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;

public class SimpleBakedModel implements IBakedModel {
    protected final List<BakedQuad> generalQuads;
    protected final List<List<BakedQuad>> faceQuads;
    protected final boolean ambientOcclusion;
    protected final boolean gui3d;
    protected final TextureAtlasSprite texture;
    protected ItemCameraTransforms cameraTransforms;

    public SimpleBakedModel(
        List<BakedQuad> par0,
        List<List<BakedQuad>> par1,
        boolean par2,
        boolean par3,
        TextureAtlasSprite par4,
        ItemCameraTransforms par5
    ) {
        this.generalQuads = par0;
        this.faceQuads = par1;
        this.ambientOcclusion = par2;
        this.gui3d = par3;
        this.texture = par4;
        this.cameraTransforms = par5;
    }

    @Override
    public List<BakedQuad> getFaceQuads(EnumFacing par0) {
        return this.faceQuads.get(par0.ordinal());
    }

    @Override
    public List<BakedQuad> getGeneralQuads() {
        return this.generalQuads;
    }

    @Override
    public boolean isAmbientOcclusion() {
        return this.ambientOcclusion;
    }

    @Override
    public boolean isGui3d() {
        return this.gui3d;
    }

    @Override
    public boolean isBuiltInRenderer() {
        return false;
    }

    @Override
    public TextureAtlasSprite getParticleTexture() {
        return this.texture;
    }

    @Override
    public ItemCameraTransforms getItemCameraTransforms() {
        return this.cameraTransforms;
    }

    void setCameraTransforms(ItemCameraTransforms par0) {
        this.cameraTransforms = par0;
    }

    public static class Builder {
        private final List<BakedQuad> builderGeneralQuads = Lists.newArrayList();
        private final List<List<BakedQuad>> builderFaceQuads = Lists.newArrayListWithCapacity(6);
        private final boolean builderAmbientOcclusion;
        private TextureAtlasSprite builderTexture;
        private boolean builderGui3d;
        private ItemCameraTransforms builderCameraTransforms;

        public Builder(ModelBlock par0) {
            this(par0.isAmbientOcclusion(), par0.isGui3d(), par0.getAllTransforms());
        }

        public Builder(IBakedModel par0, TextureAtlasSprite par1) {
            this(par0.isAmbientOcclusion(), par0.isGui3d(), par0.getItemCameraTransforms());
            this.builderTexture = par0.getParticleTexture();

            for (EnumFacing var6 : EnumFacing.values()) {
                this.addFaceBreakingFours(par0, par1, var6);
            }

            this.addGeneralBreakingFours(par0, par1);
        }

        private void addFaceBreakingFours(IBakedModel par0, TextureAtlasSprite par1, EnumFacing par2) {
            for (BakedQuad var5 : par0.getFaceQuads(par2)) {
                this.addFaceQuad(par2, new BreakingFour(var5, par1));
            }
        }

        private void addGeneralBreakingFours(IBakedModel par0, TextureAtlasSprite par1) {
            for (BakedQuad var4 : par0.getGeneralQuads()) {
                this.addGeneralQuad(new BreakingFour(var4, par1));
            }
        }

        private Builder(boolean par0, boolean par1, ItemCameraTransforms par2) {
            for (EnumFacing var7 : EnumFacing.values()) {
                this.builderFaceQuads.add(Lists.newArrayList());
            }

            this.builderAmbientOcclusion = par0;
            this.builderGui3d = par1;
            this.builderCameraTransforms = par2;
        }

        public SimpleBakedModel.Builder addFaceQuad(EnumFacing par0, BakedQuad par1) {
            this.builderFaceQuads.get(par0.ordinal()).add(par1);
            return this;
        }

        public SimpleBakedModel.Builder addGeneralQuad(BakedQuad par0) {
            this.builderGeneralQuads.add(par0);
            return this;
        }

        public SimpleBakedModel.Builder setTexture(TextureAtlasSprite par0) {
            this.builderTexture = par0;
            return this;
        }

        public IBakedModel makeBakedModel() {
            if (this.builderTexture == null) {
                throw new RuntimeException("Missing particle!");
            } else {
                return new SimpleBakedModel(
                    this.builderGeneralQuads,
                    this.builderFaceQuads,
                    this.builderAmbientOcclusion,
                    this.builderGui3d,
                    this.builderTexture,
                    this.builderCameraTransforms
                );
            }
        }
    }
}
