package net.minecraft.client.resources.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.util.RegistrySimple;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.util.vector.Vector3f;

public class ModelDeduplicator {
   private final HashMap<ModelDeduplicator.IntArrayKey, int[]> vertexDataCache = new HashMap<>();
   private final HashMap<ModelDeduplicator.TransformsKey, ItemCameraTransforms> transformsCache = new HashMap<>();
   private final HashMap<ResourceLocation, ResourceLocation> resourceLocationCache = new HashMap<>();
   private int dedupedVertexArrays;
   private int dedupedTransforms;
   private int dedupedResourceLocations;
   private int modelCount;
   private long startTime;

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Accidentally destroyed if statement, the decompiled code is not correct!
   // CFNOTE: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void deduplicateRegistry(RegistrySimple<ModelResourceLocation, IBakedModel> var1) {
      label33: {
         label32: {
            this.startTime = System.currentTimeMillis();
            this.dedupedVertexArrays = 0;
            this.dedupedTransforms = 0;
            this.dedupedResourceLocations = 0;
            this.modelCount = 0;
            Iterator var8 = var1.getKeys().iterator();
            if (var8.hasNext())
            ModelResourceLocation var3 = (ModelResourceLocation)var8.next();
            this.deduplicateMRL(var3);
            IBakedModel var9 = (IBakedModel)var1.getObject(var3);
            if (var9 instanceof SimpleBakedModel) {
               this.deduplicateSimpleBakedModel((SimpleBakedModel)var9);
            }

            this.modelCount++;
         }

         long var10000_1 = System.currentTimeMillis();
         Object var10001_1 = var0_2;
         var10001_2 = ((ModelDeduplicator)var10001_1).startTime;
         <unknown> var2;
         var10000_2 = var2_1 = var10000_1 - var10001_2;
         var10000_3 = var0_2;
         var10000_4 = ((ModelDeduplicator)var10000_3).dedupedVertexArrays;
         var10000_5 = var10000_4;
         var10001_3 = 28L;
         var10000_6 *= var10001_3;
         var10001_4 = 4L;
         var10000_7 *= var10001_4;
         var10001_5 = var0_2;
         var10001_6 = ((ModelDeduplicator)var10001_5).dedupedTransforms;
         var10001_7 = var10001_6;
         long var10002_1 = 80L;
         var10001_8 *= var10002_1;
         var10000_8 += var10001_8;
         var10001_9 = var0_2;
         var10001_10 = ((ModelDeduplicator)var10001_9).dedupedResourceLocations;
         var10001_11 = var10001_10;
         var10002_2 = 16L;
         var10001_12 *= var10002_2;
         var10000_9 += var10001_12;
         var10001_13 = 1024L;
         <unknown> var4;
         var10000_10 = var4_1 = var10000_9 / var10001_13;
         var10000_11 = System.out;
         var10001_14 = new StringBuilder;
         var10002_3 = var10001_14;
         var10002_3.<init>();
         var10002_4 = "[FoamFix-Dedup] Models: ";
         var10001_15 = var10001_14.append(var10002_4);
         var10002_5 = var0_2;
         var10002_6 = ((ModelDeduplicator)var10002_5).modelCount;
         var10001_16 = var10001_15.append(var10002_6);
         var10002_7 = " | VtxArrays: ";
         var10001_17 = var10001_16.append(var10002_7);
         var10002_8 = var0_2;
         var10002_9 = ((ModelDeduplicator)var10002_8).dedupedVertexArrays;
         var10001_18 = var10001_17.append(var10002_9);
         var10002_10 = " | Transforms: ";
         var10001_19 = var10001_18.append(var10002_10);
         var10002_11 = var0_2;
         var10002_12 = ((ModelDeduplicator)var10002_11).dedupedTransforms;
         var10001_20 = var10001_19.append(var10002_12);
         var10002_13 = " | RLocations: ";
         var10001_21 = var10001_20.append(var10002_13);
         var10002_14 = var0_2;
         var10002_15 = ((ModelDeduplicator)var10002_14).dedupedResourceLocations;
         var10001_22 = var10001_21.append(var10002_15);
         var10002_16 = " | ~";
         var10001_23 = var10001_22.append(var10002_16);
         var10002_17 = var4_1;
         var10001_24 = var10001_23.append(var10002_17);
         var10002_18 = " KB saved | ";
         var10001_25 = var10001_24.append(var10002_18);
         var10002_19 = var2_1;
         var10001_26 = var10001_25.append(var10002_19);
         var10002_20 = " ms";
         var10001_27 = var10001_26.append(var10002_20);
         var10001_28 = var10001_27.toString();
         var10000_11.println(var10001_28);
      }
   }

   private void deduplicateSimpleBakedModel(SimpleBakedModel var1) {
      ItemCameraTransforms var2 = var1.cameraTransforms;
      ItemCameraTransforms var3 = this.deduplicateTransforms(var2);
      if (var3 != var2) {
         var1.setCameraTransforms(var3);
      }

      this.deduplicateQuadList(var1.generalQuads);

      for (List var5 : var1.faceQuads) {
         this.deduplicateQuadList(var5);
      }

      if (var1.generalQuads instanceof ArrayList) {
         ((ArrayList)var1.generalQuads).trimToSize();
      }

      for (List var7 : var1.faceQuads) {
         if (var7 instanceof ArrayList) {
            ((ArrayList)var7).trimToSize();
         }
      }
   }

   private void deduplicateQuadList(List<BakedQuad> var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         BakedQuad var3 = (BakedQuad)var1.get(var2);
         if (var3 != null) {
            int[] var4 = var3.getVertexData();
            if (var4 != null && var4.length > 0) {
               int[] var5 = this.deduplicateIntArray(var4);
               if (var5 != var4) {
                  var3.setVertexData(var5);
               }
            }
         }
      }
   }

   private int[] deduplicateIntArray(int[] var1) {
      ModelDeduplicator.IntArrayKey var2 = new ModelDeduplicator.IntArrayKey(var1);
      int[] var3 = this.vertexDataCache.get(var2);
      if (var3 != null) {
         this.dedupedVertexArrays++;
         return var3;
      } else {
         this.vertexDataCache.put(var2, var1);
         return var1;
      }
   }

   private ItemCameraTransforms deduplicateTransforms(ItemCameraTransforms var1) {
      if (var1 == null) {
         return null;
      } else {
         ModelDeduplicator.TransformsKey var2 = new ModelDeduplicator.TransformsKey(var1);
         ItemCameraTransforms var3 = this.transformsCache.get(var2);
         if (var3 != null) {
            this.dedupedTransforms++;
            return var3;
         } else {
            this.transformsCache.put(var2, var1);
            return var1;
         }
      }
   }

   private <T extends ResourceLocation> T deduplicateRL(T var1) {
      if (var1 == null) {
         return null;
      } else {
         ResourceLocation var2 = this.resourceLocationCache.get(var1);
         if (var2 != null) {
            this.dedupedResourceLocations++;
            return (T)var2;
         } else {
            this.resourceLocationCache.put(var1, var1);
            return (T)var1;
         }
      }
   }

   private ModelResourceLocation deduplicateMRL(ModelResourceLocation var1) {
      ResourceLocation var2 = this.resourceLocationCache.get(var1);
      if (var2 != null) {
         this.dedupedResourceLocations++;
         return (ModelResourceLocation)var2;
      } else {
         this.resourceLocationCache.put(var1, var1);
         return var1;
      }
   }

   public int getDeduplicatedCount() {
      return this.dedupedVertexArrays + this.dedupedTransforms + this.dedupedResourceLocations;
   }

   public int getModelCount() {
      return this.modelCount;
   }

   public long getElapsedMs() {
      return System.currentTimeMillis() - this.startTime;
   }

   private static final class IntArrayKey {
      final int[] data;

      IntArrayKey(int[] var1) {
         this.data = var1;
      }

      @Override
      public int hashCode() {
         return Arrays.hashCode(this.data);
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else {
            return !(var1 instanceof ModelDeduplicator.IntArrayKey) ? false : Arrays.equals(this.data, ((ModelDeduplicator.IntArrayKey)var1).data);
         }
      }
   }

   private static final class TransformsKey {
      final ItemCameraTransforms transforms;

      TransformsKey(ItemCameraTransforms var1) {
         this.transforms = var1;
      }

      private static int hashVec(Vector3f var0) {
         return (Float.floatToIntBits(var0.getX()) * 31 + Float.floatToIntBits(var0.getY())) * 31 + Float.floatToIntBits(var0.getZ());
      }

      private static int hashTransform(ItemTransformVec3f var0) {
         return (hashVec(var0.rotation) * 31 + hashVec(var0.translation)) * 31 + hashVec(var0.scale);
      }

      @Override
      public int hashCode() {
         int var1 = 31 + hashTransform(this.transforms.thirdPerson);
         var1 = var1 * 31 + hashTransform(this.transforms.firstPerson);
         var1 = var1 * 31 + hashTransform(this.transforms.head);
         var1 = var1 * 31 + hashTransform(this.transforms.gui);
         var1 = var1 * 31 + hashTransform(this.transforms.ground);
         return var1 * 31 + hashTransform(this.transforms.fixed);
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof ModelDeduplicator.TransformsKey)) {
            return false;
         } else {
            ItemCameraTransforms var2 = ((ModelDeduplicator.TransformsKey)var1).transforms;
            return this.transforms.thirdPerson.equals(var2.thirdPerson)
               && this.transforms.firstPerson.equals(var2.firstPerson)
               && this.transforms.head.equals(var2.head)
               && this.transforms.gui.equals(var2.gui)
               && this.transforms.ground.equals(var2.ground)
               && this.transforms.fixed.equals(var2.fixed);
         }
      }
   }
}
