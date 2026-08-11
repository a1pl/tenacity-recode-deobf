package net.minecraft.block.material;

public class MaterialPortal extends Material {
    public MaterialPortal(MapColor par0) {
        super(par0);
    }

    @Override
    public boolean isSolid() {
        return false;
    }

    @Override
    public boolean blocksLight() {
        return false;
    }

    @Override
    public boolean blocksMovement() {
        return false;
    }
}
