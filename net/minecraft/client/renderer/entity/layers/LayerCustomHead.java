package net.minecraft.client.renderer.entity.layers;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.StringUtils;

public class LayerCustomHead implements LayerRenderer<EntityLivingBase> {
    private final ModelRenderer field_177209_a;

    public LayerCustomHead(ModelRenderer par0) {
        this.field_177209_a = par0;
    }

    @Override
    public void doRenderLayer(
        EntityLivingBase par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        ItemStack var9 = par0.getCurrentArmor(3);
        if (var9 != null && var9.getItem() != null) {
            Item var10 = var9.getItem();
            Minecraft var11 = Minecraft.getMinecraft();
            GlStateManager.pushMatrix();
            if (par0.isSneaking()) {
                GlStateManager.translate(0.0F, 0.2F, 0.0F);
            }

            boolean var12 = par0 instanceof EntityVillager
                || par0 instanceof EntityZombie && ((EntityZombie)par0).isVillager();
            if (!var12 && par0.isChild()) {
                float var13 = 2.0F;
                float var14 = 1.4F;
                GlStateManager.scale(var14 / var13, var14 / var13, var14 / var13);
                GlStateManager.translate(0.0F, 16.0F * par7, 0.0F);
            }

            this.field_177209_dev.tenacity.postRender(0.0625F);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (var10 instanceof ItemBlock) {
                float var17 = 0.625F;
                GlStateManager.translate(0.0F, -0.25F, 0.0F);
                GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
                GlStateManager.scale(var17, -var17, -var17);
                if (var12) {
                    GlStateManager.translate(0.0F, 0.1875F, 0.0F);
                }

                var11.getItemRenderer().renderItem(par0, var9, ItemCameraTransforms.TransformType.HEAD);
            } else if (var10 == Items.skull) {
                float var18 = 1.1875F;
                GlStateManager.scale(var18, -var18, -var18);
                if (var12) {
                    GlStateManager.translate(0.0F, 0.0625F, 0.0F);
                }

                GameProfile var19 = null;
                if (var9.hasTagCompound()) {
                    NBTTagCompound var15 = var9.getTagCompound();
                    if (var15.hasKey("SkullOwner", 10)) {
                        var19 = NBTUtil.readGameProfileFromNBT(var15.getCompoundTag("SkullOwner"));
                    } else if (var15.hasKey("SkullOwner", 8)) {
                        String var16 = var15.getString("SkullOwner");
                        if (!StringUtils.isNullOrEmpty(var16)) {
                            var19 = TileEntitySkull.updateGameprofile(new GameProfile((UUID)null, var16));
                            var15.setTag("SkullOwner", NBTUtil.writeGameProfile(new NBTTagCompound(), var19));
                        }
                    }
                }

                TileEntitySkullRenderer.instance
                    .renderSkull(-0.5F, 0.0F, -0.5F, EnumFacing.UP, 180.0F, var9.getMetadata(), var19, -1);
            }

            GlStateManager.popMatrix();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }
}
