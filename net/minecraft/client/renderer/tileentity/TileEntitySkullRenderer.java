package net.minecraft.client.renderer.tileentity;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelHumanoidHead;
import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public class TileEntitySkullRenderer extends TileEntitySpecialRenderer<TileEntitySkull> {
    private static final ResourceLocation SKELETON_TEXTURES = new ResourceLocation(
        "textures/entity/skeleton/skeleton.png"
    );
    private static final ResourceLocation WITHER_SKELETON_TEXTURES = new ResourceLocation(
        "textures/entity/skeleton/wither_skeleton.png"
    );
    private static final ResourceLocation ZOMBIE_TEXTURES = new ResourceLocation("textures/entity/zombie/zombie.png");
    private static final ResourceLocation CREEPER_TEXTURES = new ResourceLocation("textures/entity/creeper/creeper.png");
    public static TileEntitySkullRenderer instance;
    private final ModelSkeletonHead skeletonHead = new ModelSkeletonHead(0, 0, 64, 32);
    private final ModelSkeletonHead humanoidHead = new ModelHumanoidHead();

    public void renderTileEntityAt(TileEntitySkull par0, double par1, double par2, double par3, float par4, int par5) {
        EnumFacing var10 = EnumFacing.getFront(par0.getBlockMetadata() & 7);
        this.renderSkull(
            (float)par1,
            (float)par3,
            (float)par5,
            var10,
            par0.getSkullRotation() * 360 / 16.0F,
            par0.getSkullType(),
            par0.getPlayerProfile(),
            par5
        );
    }

    @Override
    public void setRendererDispatcher(TileEntityRendererDispatcher par0) {
        super.setRendererDispatcher(par0);
        instance = this;
    }

    public void renderSkull(
        float par0, float par1, float par2, EnumFacing par3, float par4, int par5, GameProfile par6, int par7
    ) {
        ModelSkeletonHead var9 = this.skeletonHead;
        if (par7 >= 0) {
            this.bindTexture(DESTROY_STAGES[par7]);
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.scale(4.0F, 2.0F, 1.0F);
            GlStateManager.translate(0.0625F, 0.0625F, 0.0625F);
            GlStateManager.matrixMode(5888);
        } else {
            switch (par5) {
                case 0:
                default:
                    this.bindTexture(SKELETON_TEXTURES);
                    break;
                case 1:
                    this.bindTexture(WITHER_SKELETON_TEXTURES);
                    break;
                case 2:
                    this.bindTexture(ZOMBIE_TEXTURES);
                    var9 = this.humanoidHead;
                    break;
                case 3:
                    var9 = this.humanoidHead;
                    ResourceLocation var10 = DefaultPlayerSkin.getDefaultSkinLegacy();
                    if (par6 != null) {
                        Minecraft var11 = Minecraft.getMinecraft();
                        Map var12 = var11.getSkinManager().loadSkinFromCache(par6);
                        if (var12.containsKey(Type.SKIN)) {
                            var10 = var11.getSkinManager()
                                .loadSkin((MinecraftProfileTexture)var12.get(Type.SKIN), Type.SKIN);
                        } else {
                            UUID var13 = EntityPlayer.getUUID(par6);
                            var10 = DefaultPlayerSkin.getDefaultSkin(var13);
                        }
                    }

                    this.bindTexture(var10);
                    break;
                case 4:
                    this.bindTexture(CREEPER_TEXTURES);
            }
        }

        GlStateManager.pushMatrix();
        GlStateManager.disableCull();
        if (par3 != EnumFacing.UP) {
            switch (par3) {
                case NORTH:
                    GlStateManager.translate(par0 + 0.5F, par1 + 0.25F, par2 + 0.74F);
                    break;
                case SOUTH:
                    GlStateManager.translate(par0 + 0.5F, par1 + 0.25F, par2 + 0.26F);
                    par4 = 180.0F;
                    break;
                case WEST:
                    GlStateManager.translate(par0 + 0.74F, par1 + 0.25F, par2 + 0.5F);
                    par4 = 270.0F;
                    break;
                case EAST:
                default:
                    GlStateManager.translate(par0 + 0.26F, par1 + 0.25F, par2 + 0.5F);
                    par4 = 90.0F;
            }
        } else {
            GlStateManager.translate(par0 + 0.5F, par1, par2 + 0.5F);
        }

        float var14 = 0.0625F;
        GlStateManager.enableRescaleNormal();
        GlStateManager.scale(-1.0F, -1.0F, 1.0F);
        GlStateManager.enableAlpha();
        var9.render((Entity)null, 0.0F, 0.0F, 0.0F, par4, 0.0F, var14);
        GlStateManager.popMatrix();
        if (par7 >= 0) {
            GlStateManager.matrixMode(5890);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5888);
        }
    }
}
