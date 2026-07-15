package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSilverfish;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSilverfish;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.src.Config;
import net.optifine.reflect.Reflector;

public class ModelAdapterSilverfish extends ModelAdapter {
   public ModelAdapterSilverfish() {
      super(EntitySilverfish.class, "silverfish", 0.3F);
   }

   @Override
   public ModelBase makeModel() {
      return new ModelSilverfish();
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
      if (!(var1 instanceof ModelSilverfish)) {
         return null;
      } else {
         ModelSilverfish var3 = (ModelSilverfish)var1;
         if (var2.startsWith("body")) {
            ModelRenderer[] var5 = (ModelRenderer[])Reflector.getFieldValue(var3, Reflector.ModelSilverfish_bodyParts);
            if (var5 == null) {
               return null;
            } else {
               String var9 = var2.substring(4);
               int var10 = Config.parseInt(var9, -1);
               var10--;
               return var10 >= 0 && var10 < var5.length ? var5[var10] : null;
            }
         } else if (var2.startsWith("wing")) {
            ModelRenderer[] var6 = (ModelRenderer[])Reflector.getFieldValue(var3, Reflector.ModelSilverfish_wingParts);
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
      return new String[]{"body1", "body2", "body3", "body4", "body5", "body6", "body7", "wing1", "wing2", "wing3"};
   }

   @Override
   public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
      RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
      RenderSilverfish var4 = new RenderSilverfish(var3);
      var4.mainModel = var1;
      var4.shadowSize = var2;
      return var4;
   }
}
