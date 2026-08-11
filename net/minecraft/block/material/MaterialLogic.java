package net.minecraft.block.material;

public class MaterialLogic extends Material {
    public MaterialLogic(MapColor par0) {
        super(par0);
        this.setAdventureModeExempt();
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
