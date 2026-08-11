package net.optifine.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.init.Blocks;

public class ListQuadsOverlay {
    private List<BakedQuad> listQuads = new ArrayList<>();
    private List<IBlockState> listBlockStates = new ArrayList<>();
    private List<BakedQuad> listQuadsSingle = Arrays.asList();

    public void addQuad(BakedQuad par0, IBlockState par1) {
        if (par0 != null) {
            this.listQuads.add(par0);
            this.listBlockStates.add(par1);
        }
    }

    public int size() {
        return this.listQuads.size();
    }

    public BakedQuad getQuad(int par0) {
        return this.listQuads.get(par0);
    }

    public IBlockState getBlockState(int par0) {
        return par0 >= 0 && par0 < this.listBlockStates.size()
            ? this.listBlockStates.get(par0)
            : Blocks.air.getDefaultState();
    }

    public List<BakedQuad> getListQuadsSingle(BakedQuad par0) {
        this.listQuadsSingle.set(0, par0);
        return this.listQuadsSingle;
    }

    public void clear() {
        this.listQuads.clear();
        this.listBlockStates.clear();
    }
}
