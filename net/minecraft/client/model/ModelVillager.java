package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelVillager extends ModelBase {
    public ModelRenderer villagerHead;
    public ModelRenderer villagerBody;
    public ModelRenderer villagerArms;
    public ModelRenderer rightVillagerLeg;
    public ModelRenderer leftVillagerLeg;
    public ModelRenderer villagerNose;

    public ModelVillager(float par0) {
        this(par0, 0.0F, 64, 64);
    }

    public ModelVillager(float par0, float par1, int par2, int par3) {
        this.villagerHead = new ModelRenderer(this).setTextureSize(par2, par3);
        this.villagerHead.setRotationPoint(0.0F, 0.0F + par1, 0.0F);
        this.villagerHead.setTextureOffset(0, 0).addBox(-4.0F, -10.0F, -4.0F, 8, 10, 8, par0);
        this.villagerNose = new ModelRenderer(this).setTextureSize(par2, par3);
        this.villagerNose.setRotationPoint(0.0F, par1 - 2.0F, 0.0F);
        this.villagerNose.setTextureOffset(24, 0).addBox(-1.0F, -1.0F, -6.0F, 2, 4, 2, par0);
        this.villagerHead.addChild(this.villagerNose);
        this.villagerBody = new ModelRenderer(this).setTextureSize(par2, par3);
        this.villagerBody.setRotationPoint(0.0F, 0.0F + par1, 0.0F);
        this.villagerBody.setTextureOffset(16, 20).addBox(-4.0F, 0.0F, -3.0F, 8, 12, 6, par0);
        this.villagerBody.setTextureOffset(0, 38).addBox(-4.0F, 0.0F, -3.0F, 8, 18, 6, par0 + 0.5F);
        this.villagerArms = new ModelRenderer(this).setTextureSize(par2, par3);
        this.villagerArms.setRotationPoint(0.0F, 0.0F + par1 + 2.0F, 0.0F);
        this.villagerArms.setTextureOffset(44, 22).addBox(-8.0F, -2.0F, -2.0F, 4, 8, 4, par0);
        this.villagerArms.setTextureOffset(44, 22).addBox(4.0F, -2.0F, -2.0F, 4, 8, 4, par0);
        this.villagerArms.setTextureOffset(40, 38).addBox(-4.0F, 2.0F, -2.0F, 8, 4, 4, par0);
        this.rightVillagerLeg = new ModelRenderer(this, 0, 22).setTextureSize(par2, par3);
        this.rightVillagerLeg.setRotationPoint(-2.0F, 12.0F + par1, 0.0F);
        this.rightVillagerLeg.addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4, par0);
        this.leftVillagerLeg = new ModelRenderer(this, 0, 22).setTextureSize(par2, par3);
        this.leftVillagerLeg.mirror = true;
        this.leftVillagerLeg.setRotationPoint(2.0F, 12.0F + par1, 0.0F);
        this.leftVillagerLeg.addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4, par0);
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        this.villagerHead.render(par6);
        this.villagerBody.render(par6);
        this.rightVillagerLeg.render(par6);
        this.leftVillagerLeg.render(par6);
        this.villagerArms.render(par6);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        this.villagerHead.rotateAngleY = par3 / (180.0F / (float)Math.PI);
        this.villagerHead.rotateAngleX = par4 / (180.0F / (float)Math.PI);
        this.villagerArms.rotationPointY = 3.0F;
        this.villagerArms.rotationPointZ = -1.0F;
        this.villagerArms.rotateAngleX = -0.75F;
        this.rightVillagerLeg.rotateAngleX = MathHelper.cos(par0 * 0.6662F) * 1.4F * par1 * 0.5F;
        this.leftVillagerLeg.rotateAngleX = MathHelper.cos(par0 * 0.6662F + (float) Math.PI) * 1.4F * par1 * 0.5F;
        this.rightVillagerLeg.rotateAngleY = 0.0F;
        this.leftVillagerLeg.rotateAngleY = 0.0F;
    }
}
