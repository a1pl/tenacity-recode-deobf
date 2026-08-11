package net.optifine.entity.model.anim;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.src.Config;

public enum ModelVariableType {
    POS_X("tx"),
    POS_Y("ty"),
    POS_Z("tz"),
    ANGLE_X("rx"),
    ANGLE_Y("ry"),
    ANGLE_Z("rz"),
    OFFSET_X("ox"),
    OFFSET_Y("oy"),
    OFFSET_Z("oz"),
    SCALE_X("sx"),
    SCALE_Y("sy"),
    SCALE_Z("sz");

    private String name;
    public static ModelVariableType[] VALUES = values();

    ModelVariableType(String par2) {
        this.name = par2;
    }

    public String getName() {
        return this.name;
    }

    public float getFloat(ModelRenderer par0) {
        switch (this) {
            case POS_X:
                return par0.rotationPointX;
            case POS_Y:
                return par0.rotationPointY;
            case POS_Z:
                return par0.rotationPointZ;
            case ANGLE_X:
                return par0.rotateAngleX;
            case ANGLE_Y:
                return par0.rotateAngleY;
            case ANGLE_Z:
                return par0.rotateAngleZ;
            case OFFSET_X:
                return par0.offsetX;
            case OFFSET_Y:
                return par0.offsetY;
            case OFFSET_Z:
                return par0.offsetZ;
            case SCALE_X:
                return par0.scaleX;
            case SCALE_Y:
                return par0.scaleY;
            case SCALE_Z:
                return par0.scaleZ;
            default:
                Config.warn("GetFloat not supported for: " + this);
                return 0.0F;
        }
    }

    public void setFloat(ModelRenderer par0, float par1) {
        switch (this) {
            case POS_X:
                par0.rotationPointX = par1;
                return;
            case POS_Y:
                par0.rotationPointY = par1;
                return;
            case POS_Z:
                par0.rotationPointZ = par1;
                return;
            case ANGLE_X:
                par0.rotateAngleX = par1;
                return;
            case ANGLE_Y:
                par0.rotateAngleY = par1;
                return;
            case ANGLE_Z:
                par0.rotateAngleZ = par1;
                return;
            case OFFSET_X:
                par0.offsetX = par1;
                return;
            case OFFSET_Y:
                par0.offsetY = par1;
                return;
            case OFFSET_Z:
                par0.offsetZ = par1;
                return;
            case SCALE_X:
                par0.scaleX = par1;
                return;
            case SCALE_Y:
                par0.scaleY = par1;
                return;
            case SCALE_Z:
                par0.scaleZ = par1;
                return;
            default:
                Config.warn("SetFloat not supported for: " + this);
        }
    }

    public static ModelVariableType parse(String par0) {
        for (int var1 = 0; var1 < VALUES.length; var1++) {
            ModelVariableType var2 = VALUES[var1];
            if (var2.getName().equals(par0)) {
                return var2;
            }
        }

        return null;
    }
}
