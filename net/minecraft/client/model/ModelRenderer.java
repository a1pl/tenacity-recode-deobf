package net.minecraft.client.model;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.entity.model.anim.ModelUpdater;
import net.optifine.model.ModelSprite;
import net.optifine.shaders.Shaders;
import org.lwjgl.opengl.GL11;

public class ModelRenderer {
    public float textureWidth;
    public float textureHeight;
    private int textureOffsetX;
    private int textureOffsetY;
    public float rotationPointX;
    public float rotationPointY;
    public float rotationPointZ;
    public float rotateAngleX;
    public float rotateAngleY;
    public float rotateAngleZ;
    private boolean compiled;
    private int displayList;
    public boolean mirror;
    public boolean showModel;
    public boolean isHidden;
    public List<ModelBox> cubeList;
    public List<ModelRenderer> childModels;
    public final String boxName;
    private ModelBase baseModel;
    public float offsetX;
    public float offsetY;
    public float offsetZ;
    public List spriteList = new ArrayList();
    public boolean mirrorV = false;
    public float scaleX = 1.0F;
    public float scaleY = 1.0F;
    public float scaleZ = 1.0F;
    private int countResetDisplayList;
    private ResourceLocation textureLocation = null;
    private String id = null;
    private ModelUpdater modelUpdater;
    private RenderGlobal renderGlobal = Config.getRenderGlobal();

    public ModelRenderer(ModelBase par0, String par1) {
        this.textureWidth = 64.0F;
        this.textureHeight = 32.0F;
        this.showModel = true;
        this.cubeList = Lists.newArrayList();
        this.baseModel = par0;
        par0.boxList.add(this);
        this.boxName = par1;
        this.setTextureSize(par0.textureWidth, par0.textureHeight);
    }

    public ModelRenderer(ModelBase par0) {
        this(par0, (String)null);
    }

    public ModelRenderer(ModelBase par0, int par1, int par2) {
        this(par0);
        this.setTextureOffset(par1, par2);
    }

    public void addChild(ModelRenderer par0) {
        if (this.childModels == null) {
            this.childModels = Lists.newArrayList();
        }

        this.childModels.add(par0);
    }

    public ModelRenderer setTextureOffset(int par0, int par1) {
        this.textureOffsetX = par0;
        this.textureOffsetY = par1;
        return this;
    }

    public ModelRenderer addBox(String par0, float par1, float par2, float par3, int par4, int par5, int par6) {
        par0 = this.boxName + "." + par0;
        TextureOffset var8 = this.baseModel.getTextureOffset(par0);
        this.setTextureOffset(var8.textureOffsetX, var8.textureOffsetY);
        this.cubeList
            .add(
                new ModelBox(this, this.textureOffsetX, this.textureOffsetY, par1, par2, par3, par4, par5, par6, 0.0F)
                    .setBoxName(par0)
            );
        return this;
    }

    public ModelRenderer addBox(float par0, float par1, float par2, int par3, int par4, int par5) {
        this.cubeList
            .add(new ModelBox(this, this.textureOffsetX, this.textureOffsetY, par0, par1, par2, par3, par4, par5, 0.0F));
        return this;
    }

    public ModelRenderer addBox(float par0, float par1, float par2, int par3, int par4, int par5, boolean par6) {
        this.cubeList
            .add(
                new ModelBox(
                    this, this.textureOffsetX, this.textureOffsetY, par0, par1, par2, par3, par4, par5, 0.0F, par6
                )
            );
        return this;
    }

    public void addBox(float par0, float par1, float par2, int par3, int par4, int par5, float par6) {
        this.cubeList
            .add(new ModelBox(this, this.textureOffsetX, this.textureOffsetY, par0, par1, par2, par3, par4, par5, par6));
    }

    public void setRotationPoint(float par0, float par1, float par2) {
        this.rotationPointX = par0;
        this.rotationPointY = par1;
        this.rotationPointZ = par2;
    }

    public void render(float par0) {
        if (!this.isHidden && this.showModel) {
            this.checkResetDisplayList();
            if (!this.compiled) {
                this.compileDisplayList(par0);
            }

            int var2 = 0;
            if (this.textureLocation != null && !this.renderGlobal.renderOverlayDamaged) {
                if (this.renderGlobal.renderOverlayEyes) {
                    return;
                }

                var2 = GlStateManager.getBoundTexture();
                Config.getTextureManager().bindTexture(this.textureLocation);
            }

            if (this.modelUpdater != null) {
                this.modelUpdater.update();
            }

            boolean var3 = this.scaleX != 1.0F || this.scaleY != 1.0F || this.scaleZ != 1.0F;
            GlStateManager.translate(this.offsetX, this.offsetY, this.offsetZ);
            if (this.rotateAngleX != 0.0F || this.rotateAngleY != 0.0F || this.rotateAngleZ != 0.0F) {
                GlStateManager.pushMatrix();
                GlStateManager.translate(
                    this.rotationPointX * par0, this.rotationPointY * par0, this.rotationPointZ * par0
                );
                if (this.rotateAngleZ != 0.0F) {
                    GlStateManager.rotate(this.rotateAngleZ * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
                }

                if (this.rotateAngleY != 0.0F) {
                    GlStateManager.rotate(this.rotateAngleY * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
                }

                if (this.rotateAngleX != 0.0F) {
                    GlStateManager.rotate(this.rotateAngleX * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
                }

                if (var3) {
                    GlStateManager.scale(this.scaleX, this.scaleY, this.scaleZ);
                }

                GlStateManager.callList(this.displayList);
                if (this.childModels != null) {
                    for (int var6 = 0; var6 < this.childModels.size(); var6++) {
                        this.childModels.get(var6).render(par0);
                    }
                }

                GlStateManager.popMatrix();
            } else if (this.rotationPointX == 0.0F && this.rotationPointY == 0.0F && this.rotationPointZ == 0.0F) {
                if (var3) {
                    GlStateManager.scale(this.scaleX, this.scaleY, this.scaleZ);
                }

                GlStateManager.callList(this.displayList);
                if (this.childModels != null) {
                    for (int var5 = 0; var5 < this.childModels.size(); var5++) {
                        this.childModels.get(var5).render(par0);
                    }
                }

                if (var3) {
                    GlStateManager.scale(1.0F / this.scaleX, 1.0F / this.scaleY, 1.0F / this.scaleZ);
                }
            } else {
                GlStateManager.translate(
                    this.rotationPointX * par0, this.rotationPointY * par0, this.rotationPointZ * par0
                );
                if (var3) {
                    GlStateManager.scale(this.scaleX, this.scaleY, this.scaleZ);
                }

                GlStateManager.callList(this.displayList);
                if (this.childModels != null) {
                    for (int var4 = 0; var4 < this.childModels.size(); var4++) {
                        this.childModels.get(var4).render(par0);
                    }
                }

                if (var3) {
                    GlStateManager.scale(1.0F / this.scaleX, 1.0F / this.scaleY, 1.0F / this.scaleZ);
                }

                GlStateManager.translate(
                    -this.rotationPointX * par0, -this.rotationPointY * par0, -this.rotationPointZ * par0
                );
            }

            GlStateManager.translate(-this.offsetX, -this.offsetY, -this.offsetZ);
            if (var2 != 0) {
                GlStateManager.bindTexture(var2);
            }
        }
    }

    public void renderWithRotation(float par0) {
        if (!this.isHidden && this.showModel) {
            this.checkResetDisplayList();
            if (!this.compiled) {
                this.compileDisplayList(par0);
            }

            int var2 = 0;
            if (this.textureLocation != null && !this.renderGlobal.renderOverlayDamaged) {
                if (this.renderGlobal.renderOverlayEyes) {
                    return;
                }

                var2 = GlStateManager.getBoundTexture();
                Config.getTextureManager().bindTexture(this.textureLocation);
            }

            if (this.modelUpdater != null) {
                this.modelUpdater.update();
            }

            boolean var3 = this.scaleX != 1.0F || this.scaleY != 1.0F || this.scaleZ != 1.0F;
            GlStateManager.pushMatrix();
            GlStateManager.translate(this.rotationPointX * par0, this.rotationPointY * par0, this.rotationPointZ * par0);
            if (this.rotateAngleY != 0.0F) {
                GlStateManager.rotate(this.rotateAngleY * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (this.rotateAngleX != 0.0F) {
                GlStateManager.rotate(this.rotateAngleX * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }

            if (this.rotateAngleZ != 0.0F) {
                GlStateManager.rotate(this.rotateAngleZ * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
            }

            if (var3) {
                GlStateManager.scale(this.scaleX, this.scaleY, this.scaleZ);
            }

            GlStateManager.callList(this.displayList);
            if (this.childModels != null) {
                for (int var4 = 0; var4 < this.childModels.size(); var4++) {
                    this.childModels.get(var4).render(par0);
                }
            }

            GlStateManager.popMatrix();
            if (var2 != 0) {
                GlStateManager.bindTexture(var2);
            }
        }
    }

    public void postRender(float par0) {
        if (!this.isHidden && this.showModel) {
            this.checkResetDisplayList();
            if (!this.compiled) {
                this.compileDisplayList(par0);
            }

            if (this.rotateAngleX != 0.0F || this.rotateAngleY != 0.0F || this.rotateAngleZ != 0.0F) {
                GlStateManager.translate(
                    this.rotationPointX * par0, this.rotationPointY * par0, this.rotationPointZ * par0
                );
                if (this.rotateAngleZ != 0.0F) {
                    GlStateManager.rotate(this.rotateAngleZ * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
                }

                if (this.rotateAngleY != 0.0F) {
                    GlStateManager.rotate(this.rotateAngleY * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
                }

                if (this.rotateAngleX != 0.0F) {
                    GlStateManager.rotate(this.rotateAngleX * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
                }
            } else if (this.rotationPointX != 0.0F || this.rotationPointY != 0.0F || this.rotationPointZ != 0.0F) {
                GlStateManager.translate(
                    this.rotationPointX * par0, this.rotationPointY * par0, this.rotationPointZ * par0
                );
            }
        }
    }

    private void compileDisplayList(float par0) {
        if (this.displayList == 0) {
            this.displayList = GLAllocation.generateDisplayLists(1);
        }

        GL11.glNewList(this.displayList, 4864);
        WorldRenderer var2 = Tessellator.getInstance().getWorldRenderer();

        for (int var3 = 0; var3 < this.cubeList.size(); var3++) {
            this.cubeList.get(var3).render(var2, par0);
        }

        for (int var5 = 0; var5 < this.spriteList.size(); var5++) {
            ModelSprite var4 = (ModelSprite)this.spriteList.get(var5);
            var4.render(Tessellator.getInstance(), par0);
        }

        GL11.glEndList();
        this.compiled = true;
    }

    public ModelRenderer setTextureSize(int par0, int par1) {
        this.textureWidth = par0;
        this.textureHeight = par1;
        return this;
    }

    public void addSprite(float par0, float par1, float par2, int par3, int par4, int par5, float par6) {
        this.spriteList
            .add(
                new ModelSprite(
                    this, this.textureOffsetX, this.textureOffsetY, par0, par1, par2, par3, par4, par5, par6
                )
            );
    }

    public boolean getCompiled() {
        return this.compiled;
    }

    public int getDisplayList() {
        return this.displayList;
    }

    private void checkResetDisplayList() {
        if (this.countResetDisplayList != Shaders.countResetDisplayLists) {
            this.compiled = false;
            this.countResetDisplayList = Shaders.countResetDisplayLists;
        }
    }

    public ResourceLocation getTextureLocation() {
        return this.textureLocation;
    }

    public void setTextureLocation(ResourceLocation par0) {
        this.textureLocation = par0;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String par0) {
        this.id = par0;
    }

    public void addBox(int[][] par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7) {
        this.cubeList.add(new ModelBox(this, par0, par1, par2, par3, par4, par5, par6, par7, this.mirror));
    }

    public ModelRenderer getChild(String par0) {
        if (par0 == null) {
            return null;
        }

        if (this.childModels != null) {
            for (int var2 = 0; var2 < this.childModels.size(); var2++) {
                ModelRenderer var3 = this.childModels.get(var2);
                if (par0.equals(var3.getId())) {
                    return var3;
                }
            }
        }

        return null;
    }

    public ModelRenderer getChildDeep(String par0) {
        if (par0 == null) {
            return null;
        }

        ModelRenderer var2 = this.getChild(par0);
        if (var2 != null) {
            return var2;
        }

        if (this.childModels != null) {
            for (int var3 = 0; var3 < this.childModels.size(); var3++) {
                ModelRenderer var4 = this.childModels.get(var3);
                ModelRenderer var5 = var4.getChildDeep(par0);
                if (var5 != null) {
                    return var5;
                }
            }
        }

        return null;
    }

    public void setModelUpdater(ModelUpdater par0) {
        this.modelUpdater = par0;
    }

    @Override
    public String toString() {
        StringBuffer var1 = new StringBuffer();
        var1.append(
            "id: "
                + this.id
                + ", boxes: "
                + (this.cubeList != null ? this.cubeList.size() : null)
                + ", submodels: "
                + (this.childModels != null ? this.childModels.size() : null)
        );
        return var1.toString();
    }
}
