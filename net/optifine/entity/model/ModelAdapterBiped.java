package net.optifine.entity.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public abstract class ModelAdapterBiped extends ModelAdapter {
   public ModelAdapterBiped(Class var1, String var2, float var3) {
      super(var1, var2, var3);
   }

   @Override
   public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
      if (!(var1 instanceof ModelBiped)) {
         return null;
      } else {
         ModelBiped var3 = (ModelBiped)var1;
         return var2.equals("head")
            ? var3.bipedHead
            : (
               var2.equals("headwear")
                  ? var3.bipedHeadwear
                  : (
                     var2.equals("body")
                        ? var3.bipedBody
                        : (
                           var2.equals("left_arm")
                              ? var3.bipedLeftArm
                              : (
                                 var2.equals("right_arm")
                                    ? var3.bipedRightArm
                                    : (var2.equals("left_leg") ? var3.bipedLeftLeg : (var2.equals("right_leg") ? var3.bipedRightLeg : null))
                              )
                        )
                  )
            );
      }
   }

   @Override
   public String[] getModelRendererNames() {
      return new String[]{"head", "headwear", "body", "left_arm", "right_arm", "left_leg", "right_leg"};
   }
}
