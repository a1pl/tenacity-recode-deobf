package net.minecraft.client.model;

import net.minecraft.util.Vec3;

public class PositionTextureVertex {
    public Vec3 vector3D;
    public float texturePositionX;
    public float texturePositionY;

    public PositionTextureVertex(float par0, float par1, float par2, float par3, float par4) {
        this(new Vec3(par0, par1, par2), par3, par4);
    }

    public PositionTextureVertex setTexturePosition(float par0, float par1) {
        return new PositionTextureVertex(this, par0, par1);
    }

    public PositionTextureVertex(PositionTextureVertex par0, float par1, float par2) {
        this.vector3D = par0.vector3D;
        this.texturePositionX = par1;
        this.texturePositionY = par2;
    }

    public PositionTextureVertex(Vec3 par0, float par1, float par2) {
        this.vector3D = par0;
        this.texturePositionX = par1;
        this.texturePositionY = par2;
    }
}
