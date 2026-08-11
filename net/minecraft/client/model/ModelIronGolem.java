package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityIronGolem;

public class ModelIronGolem extends ModelBase {
    public ModelRenderer ironGolemHead;
    public ModelRenderer ironGolemBody;
    public ModelRenderer ironGolemRightArm;
    public ModelRenderer ironGolemLeftArm;
    public ModelRenderer ironGolemLeftLeg;
    public ModelRenderer ironGolemRightLeg;

    public ModelIronGolem() {
        this(0.0F);
    }

    public ModelIronGolem(float par0) {
        this(par0, -7.0F);
    }

    public ModelIronGolem(float par0, float par1) {
        short var3 = 128;
        short var4 = 128;
        this.ironGolemHead = new ModelRenderer(this).setTextureSize(var3, var4);
        this.ironGolemHead.setRotationPoint(0.0F, 0.0F + par1, -2.0F);
        this.ironGolemHead.setTextureOffset(0, 0).addBox(-4.0F, -12.0F, -5.5F, 8, 10, 8, par0);
        this.ironGolemHead.setTextureOffset(24, 0).addBox(-1.0F, -5.0F, -7.5F, 2, 4, 2, par0);
        this.ironGolemBody = new ModelRenderer(this).setTextureSize(var3, var4);
        this.ironGolemBody.setRotationPoint(0.0F, 0.0F + par1, 0.0F);
        this.ironGolemBody.setTextureOffset(0, 40).addBox(-9.0F, -2.0F, -6.0F, 18, 12, 11, par0);
        this.ironGolemBody.setTextureOffset(0, 70).addBox(-4.5F, 10.0F, -3.0F, 9, 5, 6, par0 + 0.5F);
        this.ironGolemRightArm = new ModelRenderer(this).setTextureSize(var3, var4);
        this.ironGolemRightArm.setRotationPoint(0.0F, -7.0F, 0.0F);
        this.ironGolemRightArm.setTextureOffset(60, 21).addBox(-13.0F, -2.5F, -3.0F, 4, 30, 6, par0);
        this.ironGolemLeftArm = new ModelRenderer(this).setTextureSize(var3, var4);
        this.ironGolemLeftArm.setRotationPoint(0.0F, -7.0F, 0.0F);
        this.ironGolemLeftArm.setTextureOffset(60, 58).addBox(9.0F, -2.5F, -3.0F, 4, 30, 6, par0);
        this.ironGolemLeftLeg = new ModelRenderer(this, 0, 22).setTextureSize(var3, var4);
        this.ironGolemLeftLeg.setRotationPoint(-4.0F, 18.0F + par1, 0.0F);
        this.ironGolemLeftLeg.setTextureOffset(37, 0).addBox(-3.5F, -3.0F, -3.0F, 6, 16, 5, par0);
        this.ironGolemRightLeg = new ModelRenderer(this, 0, 22).setTextureSize(var3, var4);
        this.ironGolemRightLeg.mirror = true;
        this.ironGolemRightLeg.setTextureOffset(60, 0).setRotationPoint(5.0F, 18.0F + par1, 0.0F);
        this.ironGolemRightLeg.addBox(-3.5F, -3.0F, -3.0F, 6, 16, 5, par0);
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        this.ironGolemHead.render(par6);
        this.ironGolemBody.render(par6);
        this.ironGolemLeftLeg.render(par6);
        this.ironGolemRightLeg.render(par6);
        this.ironGolemRightArm.render(par6);
        this.ironGolemLeftArm.render(par6);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        this.ironGolemHead.rotateAngleY = par3 / (180.0F / (float)Math.PI);
        this.ironGolemHead.rotateAngleX = par4 / (180.0F / (float)Math.PI);
        this.ironGolemLeftLeg.rotateAngleX = -1.5F * this.func_78172_a(par0, 13.0F) * par1;
        this.ironGolemRightLeg.rotateAngleX = 1.5F * this.func_78172_a(par0, 13.0F) * par1;
        this.ironGolemLeftLeg.rotateAngleY = 0.0F;
        this.ironGolemRightLeg.rotateAngleY = 0.0F;
    }

    @Override
    public void setLivingAnimations(EntityLivingBase par0, float par1, float par2, float par3) {
        EntityIronGolem var5 = (EntityIronGolem)par0;
        int var6 = var5.getAttackTimer();
        if (var6 > 0) {
            this.ironGolemRightArm.rotateAngleX = -2.0F + 1.5F * this.func_78172_a(var6 - par3, 10.0F);
            this.ironGolemLeftArm.rotateAngleX = -2.0F + 1.5F * this.func_78172_a(var6 - par3, 10.0F);
        } else {
            int var7 = var5.getHoldRoseTick();
            if (var7 > 0) {
                this.ironGolemRightArm.rotateAngleX = -0.8F + 0.025F * this.func_78172_a(var7, 70.0F);
                this.ironGolemLeftArm.rotateAngleX = 0.0F;
            } else {
                this.ironGolemRightArm.rotateAngleX = (-0.2F + 1.5F * this.func_78172_a(par1, 13.0F)) * par2;
                this.ironGolemLeftArm.rotateAngleX = (-0.2F - 1.5F * this.func_78172_a(par1, 13.0F)) * par2;
            }
        }
    }

    private float func_78172_a(float par0, float par1) {
        return (Math.abs(par0 % par1 - par1 * 0.5F) - par1 * 0.25F) / (par1 * 0.25F);
    }
}
