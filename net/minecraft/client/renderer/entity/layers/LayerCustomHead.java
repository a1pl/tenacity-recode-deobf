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

   public LayerCustomHead(ModelRenderer var1) {
      this.field_177209_a = var1;
   }

   @Override
   public void doRenderLayer(EntityLivingBase var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      ItemStack var9 = var1.getCurrentArmor(3);
      if (var9 != null && var9.getItem() != null) {
         Item var10 = var9.getItem();
         Minecraft var11 = Minecraft.getMinecraft();
         GlStateManager.pushMatrix();
         if (var1.isSneaking()) {
            GlStateManager.translate(0.0F, 0.2F, 0.0F);
         }

         boolean var12 = var1 instanceof EntityVillager || var1 instanceof EntityZombie && ((EntityZombie)var1).isVillager();
         if (!var12 && var1.isChild()) {
            GlStateManager.scale(0.7F, 0.7F, 0.7F);
            GlStateManager.translate(0.0F, 16.0F * var8, 0.0F);
         }

         this.field_177209_a.postRender(0.0625F);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (var10 instanceof ItemBlock) {
            GlStateManager.translate(0.0F, -0.25F, 0.0F);
            GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.scale(0.625F, -0.625F, -0.625F);
            if (var12) {
               GlStateManager.translate(0.0F, 0.1875F, 0.0F);
            }

            var11.getItemRenderer().renderItem(var1, var9, ItemCameraTransforms.TransformType.HEAD);
         } else if (var10 == Items.skull) {
            GlStateManager.scale(1.1875F, -1.1875F, -1.1875F);
            if (var12) {
               GlStateManager.translate(0.0F, 0.0625F, 0.0F);
            }

            GameProfile var14 = null;
            if (var9.hasTagCompound()) {
               NBTTagCompound var15 = var9.getTagCompound();
               if (var15.hasKey("SkullOwner", 10)) {
                  var14 = NBTUtil.readGameProfileFromNBT(var15.getCompoundTag("SkullOwner"));
               } else if (var15.hasKey("SkullOwner", 8)) {
                  String var16 = var15.getString("SkullOwner");
                  if (!StringUtils.isNullOrEmpty(var16)) {
                     var14 = TileEntitySkull.updateGameprofile(new GameProfile((UUID)null, var16));
                     var15.setTag("SkullOwner", NBTUtil.writeGameProfile(new NBTTagCompound(), var14));
                  }
               }
            }

            TileEntitySkullRenderer.instance.renderSkull(-0.5F, 0.0F, -0.5F, EnumFacing.UP, 180.0F, var9.getMetadata(), var14, -1);
         }

         GlStateManager.popMatrix();
      }
   }

   @Override
   public boolean shouldCombineTextures() {
      return true;
   }
}
