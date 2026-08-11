package net.optifine.render;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelRenderer;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.optifine.BlockPosM;
import net.optifine.model.ListQuadsOverlay;

public class RenderEnv {
    private IBlockState blockState;
    private BlockPos blockPos;
    private int blockId = -1;
    private int metadata = -1;
    private int breakingAnimation = -1;
    private int smartLeaves = -1;
    private float[] quadBounds = new float[EnumFacing.VALUES.length * 2];
    private BitSet boundsFlags = new BitSet(3);
    private BlockModelRenderer.AmbientOcclusionFace aoFace = new BlockModelRenderer.AmbientOcclusionFace();
    private BlockPosM colorizerBlockPosM = null;
    private boolean[] borderFlags = null;
    private boolean[] borderFlags2 = null;
    private boolean[] borderFlags3 = null;
    private EnumFacing[] borderDirections = null;
    private List<BakedQuad> listQuadsCustomizer = new ArrayList<>();
    private List<BakedQuad> listQuadsCtmMultipass = new ArrayList<>();
    private BakedQuad[] arrayQuadsCtm1 = new BakedQuad[1];
    private BakedQuad[] arrayQuadsCtm2 = new BakedQuad[2];
    private BakedQuad[] arrayQuadsCtm3 = new BakedQuad[3];
    private BakedQuad[] arrayQuadsCtm4 = new BakedQuad[4];
    private RegionRenderCacheBuilder regionRenderCacheBuilder = null;
    private ListQuadsOverlay[] listsQuadsOverlay = new ListQuadsOverlay[EnumWorldBlockLayer.values().length];
    private boolean overlaysRendered = false;
    private static final int UNKNOWN = -1;
    private static final int FALSE = 0;
    private static final int TRUE = 1;

    public RenderEnv(IBlockState par0, BlockPos par1) {
        this.blockState = par0;
        this.blockPos = par1;
    }

    public void reset(IBlockState par0, BlockPos par1) {
        if (this.blockState != par0 || this.blockPos != par1) {
            this.blockState = par0;
            this.blockPos = par1;
            this.blockId = -1;
            this.metadata = -1;
            this.breakingAnimation = -1;
            this.smartLeaves = -1;
            this.boundsFlags.clear();
        }
    }

    public int getBlockId() {
        if (this.blockId < 0) {
            if (this.blockState instanceof BlockStateBase) {
                BlockStateBase var1 = (BlockStateBase)this.blockState;
                this.blockId = var1.getBlockId();
            } else {
                this.blockId = Block.getIdFromBlock(this.blockState.getBlock());
            }
        }

        return this.blockId;
    }

    public int getMetadata() {
        if (this.metadata < 0) {
            if (this.blockState instanceof BlockStateBase) {
                BlockStateBase var1 = (BlockStateBase)this.blockState;
                this.metadata = var1.getMetadata();
            } else {
                this.metadata = this.blockState.getBlock().getMetaFromState(this.blockState);
            }
        }

        return this.metadata;
    }

    public float[] getQuadBounds() {
        return this.quadBounds;
    }

    public BitSet getBoundsFlags() {
        return this.boundsFlags;
    }

    public BlockModelRenderer.AmbientOcclusionFace getAoFace() {
        return this.aoFace;
    }

    public boolean isBreakingAnimation(List par0) {
        if (this.breakingAnimation == -1 && par0.size() > 0) {
            if (par0.get(0) instanceof BreakingFour) {
                this.breakingAnimation = 1;
            } else {
                this.breakingAnimation = 0;
            }
        }

        return this.breakingAnimation == 1;
    }

    public boolean isBreakingAnimation(BakedQuad par0) {
        if (this.breakingAnimation < 0) {
            if (par0 instanceof BreakingFour) {
                this.breakingAnimation = 1;
            } else {
                this.breakingAnimation = 0;
            }
        }

        return this.breakingAnimation == 1;
    }

    public boolean isBreakingAnimation() {
        return this.breakingAnimation == 1;
    }

    public IBlockState getBlockState() {
        return this.blockState;
    }

    public BlockPosM getColorizerBlockPosM() {
        if (this.colorizerBlockPosM == null) {
            this.colorizerBlockPosM = new BlockPosM(0, 0, 0);
        }

        return this.colorizerBlockPosM;
    }

    public boolean[] getBorderFlags() {
        if (this.borderFlags == null) {
            this.borderFlags = new boolean[4];
        }

        return this.borderFlags;
    }

    public boolean[] getBorderFlags2() {
        if (this.borderFlags2 == null) {
            this.borderFlags2 = new boolean[4];
        }

        return this.borderFlags2;
    }

    public boolean[] getBorderFlags3() {
        if (this.borderFlags3 == null) {
            this.borderFlags3 = new boolean[4];
        }

        return this.borderFlags3;
    }

    public EnumFacing[] getBorderDirections() {
        if (this.borderDirections == null) {
            this.borderDirections = new EnumFacing[4];
        }

        return this.borderDirections;
    }

    public EnumFacing[] getBorderDirections(EnumFacing par0, EnumFacing par1, EnumFacing par2, EnumFacing par3) {
        EnumFacing[] var5 = this.getBorderDirections();
        var5[0] = par0;
        var5[1] = par1;
        var5[2] = par2;
        var5[3] = par3;
        return var5;
    }

    public boolean isSmartLeaves() {
        if (this.smartLeaves == -1) {
            if (Config.isTreesSmart() && this.blockState.getBlock() instanceof BlockLeaves) {
                this.smartLeaves = 1;
            } else {
                this.smartLeaves = 0;
            }
        }

        return this.smartLeaves == 1;
    }

    public List<BakedQuad> getListQuadsCustomizer() {
        return this.listQuadsCustomizer;
    }

    public BakedQuad[] getArrayQuadsCtm(BakedQuad par0) {
        this.arrayQuadsCtm1[0] = par0;
        return this.arrayQuadsCtm1;
    }

    public BakedQuad[] getArrayQuadsCtm(BakedQuad par0, BakedQuad par1) {
        this.arrayQuadsCtm2[0] = par0;
        this.arrayQuadsCtm2[1] = par1;
        return this.arrayQuadsCtm2;
    }

    public BakedQuad[] getArrayQuadsCtm(BakedQuad par0, BakedQuad par1, BakedQuad par2) {
        this.arrayQuadsCtm3[0] = par0;
        this.arrayQuadsCtm3[1] = par1;
        this.arrayQuadsCtm3[2] = par2;
        return this.arrayQuadsCtm3;
    }

    public BakedQuad[] getArrayQuadsCtm(BakedQuad par0, BakedQuad par1, BakedQuad par2, BakedQuad par3) {
        this.arrayQuadsCtm4[0] = par0;
        this.arrayQuadsCtm4[1] = par1;
        this.arrayQuadsCtm4[2] = par2;
        this.arrayQuadsCtm4[3] = par3;
        return this.arrayQuadsCtm4;
    }

    public List<BakedQuad> getListQuadsCtmMultipass(BakedQuad[] par0) {
        this.listQuadsCtmMultipass.clear();
        if (par0 != null) {
            for (int var2 = 0; var2 < par0.length; var2++) {
                BakedQuad var3 = par0[var2];
                this.listQuadsCtmMultipass.add(var3);
            }
        }

        return this.listQuadsCtmMultipass;
    }

    public RegionRenderCacheBuilder getRegionRenderCacheBuilder() {
        return this.regionRenderCacheBuilder;
    }

    public void setRegionRenderCacheBuilder(RegionRenderCacheBuilder par0) {
        this.regionRenderCacheBuilder = par0;
    }

    public ListQuadsOverlay getListQuadsOverlay(EnumWorldBlockLayer par0) {
        ListQuadsOverlay var2 = this.listsQuadsOverlay[par0.ordinal()];
        if (var2 == null) {
            var2 = new ListQuadsOverlay();
            this.listsQuadsOverlay[par0.ordinal()] = var2;
        }

        return var2;
    }

    public boolean isOverlaysRendered() {
        return this.overlaysRendered;
    }

    public void setOverlaysRendered(boolean par0) {
        this.overlaysRendered = par0;
    }
}
