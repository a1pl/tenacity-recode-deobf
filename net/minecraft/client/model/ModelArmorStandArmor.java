package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;

public class ModelArmorStandArmor extends ModelBiped {
    public ModelArmorStandArmor() {
        this(0.0F);
    }

    public ModelArmorStandArmor(float par0) {
        this(par0, 64, 32);
    }

    protected ModelArmorStandArmor(float par0, int par1, int par2) {
        super(par0, 0.0F, par1, par2);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        if (par6 instanceof EntityArmorStand) {
            EntityArmorStand var8 = (EntityArmorStand)par6;
            this.bipedHead.rotateAngleX = (float) (Math.PI / 180.0) * var8.getHeadRotation().getX();
            this.bipedHead.rotateAngleY = (float) (Math.PI / 180.0) * var8.getHeadRotation().getY();
            this.bipedHead.rotateAngleZ = (float) (Math.PI / 180.0) * var8.getHeadRotation().getZ();
            this.bipedHead.setRotationPoint(0.0F, 1.0F, 0.0F);
            this.bipedBody.rotateAngleX = (float) (Math.PI / 180.0) * var8.getBodyRotation().getX();
            this.bipedBody.rotateAngleY = (float) (Math.PI / 180.0) * var8.getBodyRotation().getY();
            this.bipedBody.rotateAngleZ = (float) (Math.PI / 180.0) * var8.getBodyRotation().getZ();
            this.bipedLeftArm.rotateAngleX = (float) (Math.PI / 180.0) * var8.getLeftArmRotation().getX();
            this.bipedLeftArm.rotateAngleY = (float) (Math.PI / 180.0) * var8.getLeftArmRotation().getY();
            this.bipedLeftArm.rotateAngleZ = (float) (Math.PI / 180.0) * var8.getLeftArmRotation().getZ();
            this.bipedRightArm.rotateAngleX = (float) (Math.PI / 180.0) * var8.getRightArmRotation().getX();
            this.bipedRightArm.rotateAngleY = (float) (Math.PI / 180.0) * var8.getRightArmRotation().getY();
            this.bipedRightArm.rotateAngleZ = (float) (Math.PI / 180.0) * var8.getRightArmRotation().getZ();
            this.bipedLeftLeg.rotateAngleX = (float) (Math.PI / 180.0) * var8.getLeftLegRotation().getX();
            this.bipedLeftLeg.rotateAngleY = (float) (Math.PI / 180.0) * var8.getLeftLegRotation().getY();
            this.bipedLeftLeg.rotateAngleZ = (float) (Math.PI / 180.0) * var8.getLeftLegRotation().getZ();
            this.bipedLeftLeg.setRotationPoint(1.9F, 11.0F, 0.0F);
            this.bipedRightLeg.rotateAngleX = (float) (Math.PI / 180.0) * var8.getRightLegRotation().getX();
            this.bipedRightLeg.rotateAngleY = (float) (Math.PI / 180.0) * var8.getRightLegRotation().getY();
            this.bipedRightLeg.rotateAngleZ = (float) (Math.PI / 180.0) * var8.getRightLegRotation().getZ();
            this.bipedRightLeg.setRotationPoint(-1.9F, 11.0F, 0.0F);
            copyModelAngles(this.bipedHead, this.bipedHeadwear);
        }
    }
}
