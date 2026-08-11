package net.minecraft.client.renderer;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.client.resources.model.WeightedBakedModel;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.WorldType;

public class BlockRendererDispatcher implements IResourceManagerReloadListener {
    private BlockModelShapes blockModelShapes;
    private final GameSettings gameSettings;
    private final BlockModelRenderer blockModelRenderer = new BlockModelRenderer();
    private final ChestRenderer chestRenderer = new ChestRenderer();
    private final BlockFluidRenderer fluidRenderer = new BlockFluidRenderer();

    public BlockRendererDispatcher(BlockModelShapes par0, GameSettings par1) {
        this.blockModelShapes = par0;
        this.gameSettings = par1;
    }

    public BlockModelShapes getBlockModelShapes() {
        return this.blockModelShapes;
    }

    public void renderBlockDamage(IBlockState par0, BlockPos par1, TextureAtlasSprite par2, IBlockAccess par3) {
        Block var5 = par0.getBlock();
        int var6 = var5.getRenderType();
        if (var6 == 3) {
            par0 = var5.getActualState(par0, par3, par1);
            IBakedModel var7 = this.blockModelShapes.getModelForState(par0);
            IBakedModel var8 = new SimpleBakedModel.Builder(var7, par2).makeBakedModel();
            this.blockModelRenderer.renderModel(par3, var8, par0, par1, Tessellator.getInstance().getWorldRenderer());
        }
    }

    public boolean renderBlock(IBlockState par0, BlockPos par1, IBlockAccess par2, WorldRenderer par3) {
        try {
            int var5 = par0.getBlock().getRenderType();
            if (var5 == -1) {
                return false;
            }

            switch (var5) {
                case 1:
                    return this.fluidRenderer.renderFluid(par2, par0, par1, par3);
                case 2:
                    return false;
                case 3:
                    IBakedModel var9 = this.getModelFromBlockState(par0, par2, par1);
                    return this.blockModelRenderer.renderModel(par2, var9, par0, par1, par3);
                default:
                    return false;
            }
        } catch (Throwable var8) {
            CrashReport var6 = CrashReport.makeCrashReport(var8, "Tesselating block in world");
            CrashReportCategory var7 = var6.makeCategory("Block being tesselated");
            CrashReportCategory.addBlockInfo(var7, par1, par0.getBlock(), par0.getBlock().getMetaFromState(par0));
            throw new ReportedException(var6);
        }
    }

    public BlockModelRenderer getBlockModelRenderer() {
        return this.blockModelRenderer;
    }

    private IBakedModel getBakedModel(IBlockState par0, BlockPos par1) {
        IBakedModel var3 = this.blockModelShapes.getModelForState(par0);
        if (par1 != null && this.gameSettings.allowBlockAlternatives && var3 instanceof WeightedBakedModel) {
            var3 = ((WeightedBakedModel)var3).getAlternativeModel(MathHelper.getPositionRandom(par1));
        }

        return var3;
    }

    public IBakedModel getModelFromBlockState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        Block var4 = par0.getBlock();
        if (par1.getWorldType() != WorldType.DEBUG_WORLD) {
            try {
                par0 = var4.getActualState(par0, par1, par2);
            } catch (Exception var6) {
            }
        }

        IBakedModel var5 = this.blockModelShapes.getModelForState(par0);
        if (par2 != null && this.gameSettings.allowBlockAlternatives && var5 instanceof WeightedBakedModel) {
            var5 = ((WeightedBakedModel)var5).getAlternativeModel(MathHelper.getPositionRandom(par2));
        }

        return var5;
    }

    public void renderBlockBrightness(IBlockState par0, float par1) {
        int var3 = par0.getBlock().getRenderType();
        if (var3 != -1) {
            switch (var3) {
                case 1:
                default:
                    break;
                case 2:
                    this.chestRenderer.renderChestBrightness(par0.getBlock(), par1);
                    break;
                case 3:
                    IBakedModel var4 = this.getBakedModel(par0, (BlockPos)null);
                    this.blockModelRenderer.renderModelBrightness(var4, par0, par1, true);
            }
        }
    }

    public boolean isRenderTypeChest(Block par0, int par1) {
        if (par0 == null) {
            return false;
        }

        int var3 = par0.getRenderType();
        return var3 == 3 ? false : var3 == 2;
    }

    @Override
    public void onResourceManagerReload(IResourceManager par0) {
        this.fluidRenderer.initAtlasSprites();
    }
}
