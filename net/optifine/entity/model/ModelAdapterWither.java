package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelWither;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderWither;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.src.Config;
import net.optifine.reflect.Reflector;

public class ModelAdapterWither extends ModelAdapter {
   public ModelAdapterWither() {
      super(EntityWither.class, "wither", 0.5F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelWither(0.0F);
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
      if (!(var1 instanceof ModelWither)) {
         return null;
      } else {
         ModelWither var3 = (ModelWither)var1;
         if (var2.startsWith("body")) {
            ModelRenderer[] var5 = (ModelRenderer[])Reflector.getFieldValue(var3, Reflector.ModelWither_bodyParts);
            if (var5 == null) {
               return null;
            } else {
               String var9 = var2.substring(4);
               int var10 = Config.parseInt(var9, -1);
               var10--;
               return var10 >= 0 && var10 < var5.length ? var5[var10] : null;
            }
         } else if (var2.startsWith("head")) {
            ModelRenderer[] var6 = (ModelRenderer[])Reflector.getFieldValue(var3, Reflector.ModelWither_heads);
            if (var6 == null) {
               return null;
            } else {
               String var7 = var2.substring(4);
               int var8 = Config.parseInt(var7, -1);
               var8--;
               return var8 >= 0 && var8 < var6.length ? var6[var8] : null;
            }
         } else {
            return null;
         }
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"body1", "body2", "body3", "head1", "head2", "head3"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
      RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
      RenderWither var4 = new RenderWither(var3);
      var4.mainModel = var1;
      var4.shadowSize = var2;
      return var4;
   }
}
