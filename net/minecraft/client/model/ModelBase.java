package net.minecraft.client.model;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public abstract class ModelBase {
    public float swingProgress;
    public boolean isRiding;
    public boolean isChild = true;
    public List<ModelRenderer> boxList = Lists.newArrayList();
    private final Map<String, TextureOffset> modelTextureMap = Maps.newHashMap();
    public int textureWidth = 64;
    public int textureHeight = 32;

    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
    }

    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
    }

    public void setLivingAnimations(EntityLivingBase par0, float par1, float par2, float par3) {
    }

    public ModelRenderer getRandomModelBox(Random par0) {
        return this.boxList.get(par0.nextInt(this.boxList.size()));
    }

    protected void setTextureOffset(String par0, int par1, int par2) {
        this.modelTextureMap.put(par0, new TextureOffset(par1, par2));
    }

    public TextureOffset getTextureOffset(String par0) {
        return this.modelTextureMap.get(par0);
    }

    public static void copyModelAngles(ModelRenderer par0, ModelRenderer par1) {
        par1.rotateAngleX = par0.rotateAngleX;
        par1.rotateAngleY = par0.rotateAngleY;
        par1.rotateAngleZ = par0.rotateAngleZ;
        par1.rotationPointX = par0.rotationPointX;
        par1.rotationPointY = par0.rotationPointY;
        par1.rotationPointZ = par0.rotationPointZ;
    }

    public void setModelAttributes(ModelBase par0) {
        this.swingProgress = par0.swingProgress;
        this.isRiding = par0.isRiding;
        this.isChild = par0.isChild;
    }
}
