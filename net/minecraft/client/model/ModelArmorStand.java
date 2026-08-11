package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;

public class ModelArmorStand extends ModelArmorStandArmor {
    public ModelRenderer standRightSide;
    public ModelRenderer standLeftSide;
    public ModelRenderer standWaist;
    public ModelRenderer standBase;

    public ModelArmorStand() {
        this(0.0F);
    }

    public ModelArmorStand(float par0) {
        super(par0, 64, 64);
        this.bipedHead = new ModelRenderer(this, 0, 0);
        this.bipedHead.addBox(-1.0F, -7.0F, -1.0F, 2, 7, 2, par0);
        this.bipedHead.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.bipedBody = new ModelRenderer(this, 0, 26);
        this.bipedBody.addBox(-6.0F, 0.0F, -1.5F, 12, 3, 3, par0);
        this.bipedBody.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.bipedRightArm = new ModelRenderer(this, 24, 0);
        this.bipedRightArm.addBox(-2.0F, -2.0F, -1.0F, 2, 12, 2, par0);
        this.bipedRightArm.setRotationPoint(-5.0F, 2.0F, 0.0F);
        this.bipedLeftArm = new ModelRenderer(this, 32, 16);
        this.bipedLeftArm.mirror = true;
        this.bipedLeftArm.addBox(0.0F, -2.0F, -1.0F, 2, 12, 2, par0);
        this.bipedLeftArm.setRotationPoint(5.0F, 2.0F, 0.0F);
        this.bipedRightLeg = new ModelRenderer(this, 8, 0);
        this.bipedRightLeg.addBox(-1.0F, 0.0F, -1.0F, 2, 11, 2, par0);
        this.bipedRightLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);
        this.bipedLeftLeg = new ModelRenderer(this, 40, 16);
        this.bipedLeftLeg.mirror = true;
        this.bipedLeftLeg.addBox(-1.0F, 0.0F, -1.0F, 2, 11, 2, par0);
        this.bipedLeftLeg.setRotationPoint(1.9F, 12.0F, 0.0F);
        this.standRightSide = new ModelRenderer(this, 16, 0);
        this.standRightSide.addBox(-3.0F, 3.0F, -1.0F, 2, 7, 2, par0);
        this.standRightSide.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.standRightSide.showModel = true;
        this.standLeftSide = new ModelRenderer(this, 48, 16);
        this.standLeftSide.addBox(1.0F, 3.0F, -1.0F, 2, 7, 2, par0);
        this.standLeftSide.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.standWaist = new ModelRenderer(this, 0, 48);
        this.standWaist.addBox(-4.0F, 10.0F, -1.0F, 8, 2, 2, par0);
        this.standWaist.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.standBase = new ModelRenderer(this, 0, 32);
        this.standBase.addBox(-6.0F, 11.0F, -6.0F, 12, 1, 12, par0);
        this.standBase.setRotationPoint(0.0F, 12.0F, 0.0F);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        super.setRotationAngles(par0, par1, par2, par3, par4, par5, par6);
        if (par6 instanceof EntityArmorStand) {
            EntityArmorStand var8 = (EntityArmorStand)par6;
            this.bipedLeftArm.showModel = var8.getShowArms();
            this.bipedRightArm.showModel = var8.getShowArms();
            this.standBase.showModel = !var8.hasNoBasePlate();
            this.bipedLeftLeg.setRotationPoint(1.9F, 12.0F, 0.0F);
            this.bipedRightLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);
            this.standRightSide.rotateAngleX = (float) (Math.PI / 180.0) * var8.getBodyRotation().getX();
            this.standRightSide.rotateAngleY = (float) (Math.PI / 180.0) * var8.getBodyRotation().getY();
            this.standRightSide.rotateAngleZ = (float) (Math.PI / 180.0) * var8.getBodyRotation().getZ();
            this.standLeftSide.rotateAngleX = (float) (Math.PI / 180.0) * var8.getBodyRotation().getX();
            this.standLeftSide.rotateAngleY = (float) (Math.PI / 180.0) * var8.getBodyRotation().getY();
            this.standLeftSide.rotateAngleZ = (float) (Math.PI / 180.0) * var8.getBodyRotation().getZ();
            this.standWaist.rotateAngleX = (float) (Math.PI / 180.0) * var8.getBodyRotation().getX();
            this.standWaist.rotateAngleY = (float) (Math.PI / 180.0) * var8.getBodyRotation().getY();
            this.standWaist.rotateAngleZ = (float) (Math.PI / 180.0) * var8.getBodyRotation().getZ();
            float var9 = (var8.getLeftLegRotation().getX() + var8.getRightLegRotation().getX()) / 2.0F;
            float var10 = (var8.getLeftLegRotation().getY() + var8.getRightLegRotation().getY()) / 2.0F;
            float var11 = (var8.getLeftLegRotation().getZ() + var8.getRightLegRotation().getZ()) / 2.0F;
            this.standBase.rotateAngleX = 0.0F;
            this.standBase.rotateAngleY = (float) (Math.PI / 180.0) * -par6.rotationYaw;
            this.standBase.rotateAngleZ = 0.0F;
        }
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        super.render(par0, par1, par2, par3, par4, par5, par6);
        GlStateManager.pushMatrix();
        if (this.isChild) {
            float var8 = 2.0F;
            GlStateManager.scale(1.0F / var8, 1.0F / var8, 1.0F / var8);
            GlStateManager.translate(0.0F, 24.0F * par6, 0.0F);
            this.standRightSide.render(par6);
            this.standLeftSide.render(par6);
            this.standWaist.render(par6);
            this.standBase.render(par6);
        } else {
            if (par0.isSneaking()) {
                GlStateManager.translate(0.0F, 0.2F, 0.0F);
            }

            this.standRightSide.render(par6);
            this.standLeftSide.render(par6);
            this.standWaist.render(par6);
            this.standBase.render(par6);
        }

        GlStateManager.popMatrix();
    }

    @Override
    public void postRenderArm(float par0) {
        boolean var2 = this.bipedRightArm.showModel;
        this.bipedRightArm.showModel = true;
        super.postRenderArm(par0);
        this.bipedRightArm.showModel = var2;
    }
}
