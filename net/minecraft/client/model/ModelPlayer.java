package net.minecraft.client.model;

import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.impl.mods.CustomModel;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelPlayer extends ModelBiped {
    public ModelRenderer bipedLeftArmwear;
    public ModelRenderer bipedRightArmwear;
    public ModelRenderer bipedLeftLegwear;
    public ModelRenderer bipedRightLegwear;
    public ModelRenderer bipedBodyWear;
    private final ModelRenderer bipedCape;
    private final ModelRenderer bipedDeadmau5Head;
    private final boolean smallArms;
    private final ModelRenderer body;
    private ModelRenderer eye;
    private final ModelRenderer left_leg;
    private final ModelRenderer right_leg;
    private final ModelRenderer rabbitBone;
    private final ModelRenderer rabbitRleg;
    private final ModelRenderer rabbitLarm;
    public final ModelRenderer rabbitRarm;
    private final ModelRenderer rabbitLleg;
    private final ModelRenderer rabbitHead;

    public ModelPlayer(float par0, boolean par1) {
        super(par0, 0.0F, 64, 64);
        (this.rabbitBone = new ModelRenderer(this)).setRotationPoint(0.0F, 24.0F, 0.0F);
        this.rabbitBone
            .cubeList
            .add(new ModelBox(this.rabbitBone, 28, 45, -5.0F, -13.0F, -5.0F, 10, 11, 8, 0.0F, false));
        (this.rabbitRleg = new ModelRenderer(this)).setRotationPoint(-3.0F, -2.0F, -1.0F);
        this.rabbitBone.addChild(this.rabbitRleg);
        this.rabbitRleg.cubeList.add(new ModelBox(this.rabbitRleg, 0, 0, -2.0F, 0.0F, -2.0F, 4, 2, 4, 0.0F, false));
        (this.rabbitLarm = new ModelRenderer(this)).setRotationPoint(5.0F, -13.0F, -1.0F);
        this.setRotationAngle(this.rabbitLarm, 0.0F, 0.0F, -0.0873F);
        this.rabbitBone.addChild(this.rabbitLarm);
        this.rabbitLarm.cubeList.add(new ModelBox(this.rabbitLarm, 0, 0, 0.0F, 0.0F, -2.0F, 2, 8, 4, 0.0F, false));
        (this.rabbitRarm = new ModelRenderer(this)).setRotationPoint(-5.0F, -13.0F, -1.0F);
        this.setRotationAngle(this.rabbitRarm, 0.0F, 0.0F, 0.0873F);
        this.rabbitBone.addChild(this.rabbitRarm);
        this.rabbitRarm.cubeList.add(new ModelBox(this.rabbitRarm, 0, 0, -2.0F, 0.0F, -2.0F, 2, 8, 4, 0.0F, false));
        (this.rabbitLleg = new ModelRenderer(this)).setRotationPoint(3.0F, -2.0F, -1.0F);
        this.rabbitBone.addChild(this.rabbitLleg);
        this.rabbitLleg.cubeList.add(new ModelBox(this.rabbitLleg, 0, 0, -2.0F, 0.0F, -2.0F, 4, 2, 4, 0.0F, false));
        (this.rabbitHead = new ModelRenderer(this)).setRotationPoint(0.0F, -14.0F, -1.0F);
        this.rabbitBone.addChild(this.rabbitHead);
        this.rabbitHead.cubeList.add(new ModelBox(this.rabbitHead, 0, 0, -3.0F, 0.0F, -4.0F, 6, 1, 6, 0.0F, false));
        this.rabbitHead.cubeList.add(new ModelBox(this.rabbitHead, 56, 0, -5.0F, -9.0F, -5.0F, 2, 3, 2, 0.0F, false));
        this.rabbitHead.cubeList.add(new ModelBox(this.rabbitHead, 56, 0, 3.0F, -9.0F, -5.0F, 2, 3, 2, 0.0F, true));
        this.rabbitHead.cubeList.add(new ModelBox(this.rabbitHead, 0, 45, -4.0F, -11.0F, -4.0F, 8, 11, 8, 0.0F, false));
        this.rabbitHead.cubeList.add(new ModelBox(this.rabbitHead, 46, 0, 1.0F, -20.0F, 0.0F, 3, 9, 1, 0.0F, false));
        this.rabbitHead.cubeList.add(new ModelBox(this.rabbitHead, 46, 0, -4.0F, -20.0F, 0.0F, 3, 9, 1, 0.0F, false));
        this.body = new ModelRenderer(this);
        this.eye = new ModelRenderer(this);
        this.body.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.eye.setTextureOffset(0, 10).addBox(-3.0F, 7.0F, -4.0F, 6, 4, 1);
        this.body.setTextureOffset(34, 8).addBox(-4.0F, 6.0F, -3.0F, 8, 12, 6);
        this.body.setTextureOffset(15, 10).addBox(-3.0F, 9.0F, 3.0F, 6, 8, 3);
        this.body.setTextureOffset(26, 0).addBox(-3.0F, 5.0F, -3.0F, 6, 1, 6);
        this.left_leg = new ModelRenderer(this);
        this.left_leg.setRotationPoint(-2.0F, 18.0F, 0.0F);
        this.left_leg.setTextureOffset(0, 0).addBox(2.9F, 0.0F, -1.5F, 3, 6, 3, 0.0F);
        this.right_leg = new ModelRenderer(this);
        this.right_leg.setRotationPoint(2.0F, 18.0F, 0.0F);
        this.right_leg.setTextureOffset(13, 0).addBox(-5.9F, 0.0F, -1.5F, 3, 6, 3);
        this.smallArms = par1;
        this.bipedDeadmau5Head = new ModelRenderer(this, 24, 0);
        this.bipedDeadmau5Head.addBox(-3.0F, -6.0F, -1.0F, 6, 6, 1, par0);
        this.bipedCape = new ModelRenderer(this, 0, 0);
        this.bipedCape.setTextureSize(64, 32);
        this.bipedCape.addBox(-5.0F, 0.0F, -1.0F, 10, 16, 1, par0);
        if (par1) {
            this.bipedLeftArm = new ModelRenderer(this, 32, 48);
            this.bipedLeftArm.addBox(-1.0F, -2.0F, -2.0F, 3, 12, 4, par0);
            this.bipedLeftArm.setRotationPoint(5.0F, 2.5F, 0.0F);
            this.bipedRightArm = new ModelRenderer(this, 40, 16);
            this.bipedRightArm.addBox(-2.0F, -2.0F, -2.0F, 3, 12, 4, par0);
            this.bipedRightArm.setRotationPoint(-5.0F, 2.5F, 0.0F);
            this.bipedLeftArmwear = new ModelRenderer(this, 48, 48);
            this.bipedLeftArmwear.addBox(-1.0F, -2.0F, -2.0F, 3, 12, 4, par0 + 0.25F);
            this.bipedLeftArmwear.setRotationPoint(5.0F, 2.5F, 0.0F);
            this.bipedRightArmwear = new ModelRenderer(this, 40, 32);
            this.bipedRightArmwear.addBox(-2.0F, -2.0F, -2.0F, 3, 12, 4, par0 + 0.25F);
            this.bipedRightArmwear.setRotationPoint(-5.0F, 2.5F, 10.0F);
        } else {
            this.bipedLeftArm = new ModelRenderer(this, 32, 48);
            this.bipedLeftArm.addBox(-1.0F, -2.0F, -2.0F, 4, 12, 4, par0);
            this.bipedLeftArm.setRotationPoint(5.0F, 2.0F, 0.0F);
            this.bipedLeftArmwear = new ModelRenderer(this, 48, 48);
            this.bipedLeftArmwear.addBox(-1.0F, -2.0F, -2.0F, 4, 12, 4, par0 + 0.25F);
            this.bipedLeftArmwear.setRotationPoint(5.0F, 2.0F, 0.0F);
            this.bipedRightArmwear = new ModelRenderer(this, 40, 32);
            this.bipedRightArmwear.addBox(-3.0F, -2.0F, -2.0F, 4, 12, 4, par0 + 0.25F);
            this.bipedRightArmwear.setRotationPoint(-5.0F, 2.0F, 10.0F);
        }

        this.bipedLeftLeg = new ModelRenderer(this, 16, 48);
        this.bipedLeftLeg.addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4, par0);
        this.bipedLeftLeg.setRotationPoint(1.9F, 12.0F, 0.0F);
        this.bipedLeftLegwear = new ModelRenderer(this, 0, 48);
        this.bipedLeftLegwear.addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4, par0 + 0.25F);
        this.bipedLeftLegwear.setRotationPoint(1.9F, 12.0F, 0.0F);
        this.bipedRightLegwear = new ModelRenderer(this, 0, 32);
        this.bipedRightLegwear.addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4, par0 + 0.25F);
        this.bipedRightLegwear.setRotationPoint(-1.9F, 12.0F, 0.0F);
        this.bipedBodyWear = new ModelRenderer(this, 16, 32);
        this.bipedBodyWear.addBox(-4.0F, 0.0F, -2.0F, 8, 12, 4, par0 + 0.25F);
        this.bipedBodyWear.setRotationPoint(0.0F, 0.0F, 0.0F);
    }

    public void setRotationAngle(ModelRenderer par0, float par1, float par2, float par3) {
        par0.rotateAngleX = par1;
        par0.rotateAngleY = par2;
        par0.rotateAngleZ = par3;
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        GlStateManager.pushMatrix();
        if (CustomModel.enabled) {
            switch (CustomModel.model.getMode()) {
                case "Among Us":
                    this.bipedHead.rotateAngleY = par4 * (float) (Math.PI / 180.0);
                    this.bipedHead.rotateAngleX = par5 * (float) (Math.PI / 180.0);
                    this.bipedBody.rotateAngleY = 0.0F;
                    this.bipedRightArm.rotationPointZ = 0.0F;
                    this.bipedRightArm.rotationPointX = -5.0F;
                    this.bipedLeftArm.rotationPointZ = 0.0F;
                    this.bipedLeftArm.rotationPointX = 5.0F;
                    float var10 = 1.0F;
                    this.bipedRightArm.rotateAngleX = MathHelper.cos(par1 * 0.6662F + MathHelper.PI)
                        * 2.0F
                        * par2
                        * 0.5F
                        / var10;
                    this.bipedLeftArm.rotateAngleX = MathHelper.cos(par1 * 0.6662F) * 2.0F * par2 * 0.5F / var10;
                    this.bipedRightArm.rotateAngleZ = 0.0F;
                    this.bipedLeftArm.rotateAngleZ = 0.0F;
                    this.right_leg.rotateAngleX = MathHelper.cos(par1 * 0.6662F) * 1.4F * par2 / var10;
                    this.left_leg.rotateAngleX = MathHelper.cos(par1 * 0.6662F + MathHelper.PI) * 1.4F * par2 / var10;
                    this.right_leg.rotateAngleY = 0.0F;
                    this.left_leg.rotateAngleY = 0.0F;
                    this.right_leg.rotateAngleZ = 0.0F;
                    this.left_leg.rotateAngleZ = 0.0F;
                    RenderUtil.color(CustomModel.getColor(par0).getRGB());
                    if (this.isChild) {
                        GlStateManager.scale(0.5, 0.5, 0.5);
                        GlStateManager.translate(0.0, 24.0 * par6, 0.0);
                        this.body.render(par6);
                        this.left_leg.render(par6);
                        this.right_leg.render(par6);
                    } else {
                        GlStateManager.translate(0.0, -0.9, 0.0);
                        GlStateManager.scale(1.8, 1.6, 1.6);
                        GlStateManager.translate(0.0, 0.14, 0.0);
                        this.body.render(par6);
                        RenderUtil.color(-16711681);
                        this.eye.render(par6);
                        RenderUtil.color(CustomModel.getColor(par0).getRGB());
                        GlStateManager.translate(0.0, -0.15, 0.0);
                        this.left_leg.render(par6);
                        this.right_leg.render(par6);
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    }

                    GlStateManager.popMatrix();
                    break;
                case "Rabbit":
                    RenderUtil.color(-1);
                    GlStateManager.scale(1.25, 1.25, 1.25);
                    GlStateManager.translate(0.0, -0.3, 0.0);
                    this.rabbitHead.rotateAngleX = this.bipedHead.rotateAngleX;
                    this.rabbitHead.rotateAngleY = this.bipedHead.rotateAngleY;
                    this.rabbitHead.rotateAngleZ = this.bipedHead.rotateAngleZ;
                    this.rabbitLarm.rotateAngleX = this.bipedLeftArm.rotateAngleX;
                    this.rabbitLarm.rotateAngleY = this.bipedLeftArm.rotateAngleY;
                    this.rabbitLarm.rotateAngleZ = this.bipedLeftArm.rotateAngleZ;
                    this.rabbitRarm.rotateAngleX = this.bipedRightArm.rotateAngleX;
                    this.rabbitRarm.rotateAngleY = this.bipedRightArm.rotateAngleY;
                    this.rabbitRarm.rotateAngleZ = this.bipedRightArm.rotateAngleZ;
                    this.rabbitRleg.rotateAngleX = this.bipedRightLeg.rotateAngleX;
                    this.rabbitRleg.rotateAngleY = this.bipedRightLeg.rotateAngleY;
                    this.rabbitRleg.rotateAngleZ = this.bipedRightLeg.rotateAngleZ;
                    this.rabbitLleg.rotateAngleX = this.bipedLeftLeg.rotateAngleX;
                    this.rabbitLleg.rotateAngleY = this.bipedLeftLeg.rotateAngleY;
                    this.rabbitLleg.rotateAngleZ = this.bipedLeftLeg.rotateAngleZ;
                    this.rabbitBone.render(par6);
                    GlStateManager.popMatrix();
            }
        } else {
            super.render(par0, par1, par2, par3, par4, par5, par6);
            if (this.isChild) {
                float var11 = 2.0F;
                GlStateManager.scale(1.0F / var11, 1.0F / var11, 1.0F / var11);
                GlStateManager.translate(0.0F, 24.0F * par6, 0.0F);
                this.bipedLeftLegwear.render(par6);
                this.bipedRightLegwear.render(par6);
                this.bipedLeftArmwear.render(par6);
                this.bipedRightArmwear.render(par6);
                this.bipedBodyWear.render(par6);
            } else {
                if (par0.isSneaking()) {
                    GlStateManager.translate(0.0F, 0.2F, 0.0F);
                }

                this.bipedLeftLegwear.render(par6);
                this.bipedRightLegwear.render(par6);
                this.bipedLeftArmwear.render(par6);
                this.bipedRightArmwear.render(par6);
                this.bipedBodyWear.render(par6);
            }

            GlStateManager.popMatrix();
        }
    }

    public void renderDeadmau5Head(float par0) {
        copyModelAngles(this.bipedHead, this.bipedDeadmau5Head);
        this.bipedDeadmau5Head.rotationPointX = 0.0F;
        this.bipedDeadmau5Head.rotationPointY = 0.0F;
        this.bipedDeadmau5Head.render(par0);
    }

    public void renderCape(float par0) {
        this.bipedCape.render(par0);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        super.setRotationAngles(par0, par1, par2, par3, par4, par5, par6);
        copyModelAngles(this.bipedLeftLeg, this.bipedLeftLegwear);
        copyModelAngles(this.bipedRightLeg, this.bipedRightLegwear);
        copyModelAngles(this.bipedLeftArm, this.bipedLeftArmwear);
        copyModelAngles(this.bipedRightArm, this.bipedRightArmwear);
        copyModelAngles(this.bipedBody, this.bipedBodyWear);
    }

    public void renderRightArm() {
        this.bipedRightArm.render(0.0625F);
        this.bipedRightArmwear.render(0.0625F);
    }

    public void renderLeftArm() {
        this.bipedLeftArm.render(0.0625F);
        this.bipedLeftArmwear.render(0.0625F);
    }

    @Override
    public void setInvisible(boolean par0) {
        super.setInvisible(par0);
        this.bipedLeftArmwear.showModel = par0;
        this.bipedRightArmwear.showModel = par0;
        this.bipedLeftLegwear.showModel = par0;
        this.bipedRightLegwear.showModel = par0;
        this.bipedBodyWear.showModel = par0;
        this.bipedCape.showModel = par0;
        this.bipedDeadmau5Head.showModel = par0;
    }

    @Override
    public void postRenderArm(float par0) {
        if (this.smallArms) {
            this.bipedRightArm.rotationPointX++;
            this.bipedRightArm.postRender(par0);
            this.bipedRightArm.rotationPointX--;
        } else {
            this.bipedRightArm.postRender(par0);
        }
    }
}
