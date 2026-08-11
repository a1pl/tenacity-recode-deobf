package net.minecraft.world.gen;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;

public class FlatLayerInfo {
    private final int field_175902_a;
    private IBlockState layerMaterial;
    private int layerCount = 1;
    private int layerMinimumY;

    public FlatLayerInfo(int par0, Block par1) {
        this(3, par0, par1);
    }

    public FlatLayerInfo(int par0, int par1, Block par2) {
        this.field_175902_a = par0;
        this.layerCount = par1;
        this.layerMaterial = par2.getDefaultState();
    }

    public FlatLayerInfo(int par0, int par1, Block par2, int par3) {
        this(par0, par1, par2);
        this.layerMaterial = par2.getStateFromMeta(par3);
    }

    public int getLayerCount() {
        return this.layerCount;
    }

    public IBlockState getLayerMaterial() {
        return this.layerMaterial;
    }

    private Block getLayerMaterialBlock() {
        return this.layerMaterial.getBlock();
    }

    private int getFillBlockMeta() {
        return this.layerMaterial.getBlock().getMetaFromState(this.layerMaterial);
    }

    public int getMinY() {
        return this.layerMinimumY;
    }

    public void setMinY(int par0) {
        this.layerMinimumY = par0;
    }

    @Override
    public String toString() {
        String var1;
        if (this.field_175902_a >= 3) {
            ResourceLocation var2 = Block.blockRegistry.getNameForObject(this.getLayerMaterialBlock());
            var1 = var2 == null ? "null" : var2.toString();
            if (this.layerCount > 1) {
                var1 = this.layerCount + "*" + var1;
            }
        } else {
            var1 = Integer.toString(Block.getIdFromBlock(this.getLayerMaterialBlock()));
            if (this.layerCount > 1) {
                var1 = this.layerCount + "x" + var1;
            }
        }

        int var3 = this.getFillBlockMeta();
        if (var3 > 0) {
            var1 = var1 + ":" + var3;
        }

        return var1;
    }
}
