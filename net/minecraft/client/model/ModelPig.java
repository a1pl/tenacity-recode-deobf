package net.minecraft.client.model;

public class ModelPig extends ModelQuadruped {
    public ModelPig() {
        this(0.0F);
    }

    public ModelPig(float par0) {
        super(6, par0);
        this.head.setTextureOffset(16, 16).addBox(-2.0F, 0.0F, -9.0F, 4, 3, 1, par0);
        this.childYOffset = 4.0F;
    }
}
