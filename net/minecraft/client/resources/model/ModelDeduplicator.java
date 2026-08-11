package net.minecraft.client.resources.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.util.RegistrySimple;
import net.minecraft.util.ResourceLocation;
import org.lwjglx.util.vector.Vector3f;

public class ModelDeduplicator {
    public static boolean ENABLED = true;
    private final HashMap<ModelDeduplicator.IntArrayKey, int[]> vertexDataCache = new HashMap<>();
    private final HashMap<ModelDeduplicator.TransformsKey, ItemCameraTransforms> transformsCache = new HashMap<>();
    private final HashMap<ResourceLocation, ResourceLocation> resourceLocationCache = new HashMap<>();
    private int dedupedVertexArrays;
    private int dedupedTransforms;
    private int dedupedResourceLocations;
    private int modelCount;
    private long startTime;

    public void deduplicateRegistry(RegistrySimple<ModelResourceLocation, IBakedModel> par0) {
        if (ENABLED) {
            this.startTime = System.currentTimeMillis();
            this.dedupedVertexArrays = 0;
            this.dedupedTransforms = 0;
            this.dedupedResourceLocations = 0;
            this.modelCount = 0;

            try {
                for (ModelResourceLocation var3 : par0.getKeys()) {
                    try {
                        this.deduplicateMRL(var3);
                        IBakedModel var4 = (IBakedModel)par0.getObject(var3);
                        if (var4 instanceof SimpleBakedModel) {
                            this.deduplicateSimpleBakedModel((SimpleBakedModel)var4);
                        }

                        this.modelCount++;
                    } catch (Exception var6) {
                    }
                }
            } catch (Exception var7) {
            }

            long var8 = System.currentTimeMillis() - this.startTime;
            long var9 = (
                    this.dedupedVertexArrays * 28L * 4L
                        + this.dedupedTransforms * 80L
                        + this.dedupedResourceLocations * 16L
                )
                / 1024L;
            System.out
                .println(
                    "[FoamFix-Dedup] Models: "
                        + this.modelCount
                        + " | VtxArrays: "
                        + this.dedupedVertexArrays
                        + " | Transforms: "
                        + this.dedupedTransforms
                        + " | RLocations: "
                        + this.dedupedResourceLocations
                        + " | ~"
                        + var9
                        + " KB saved | "
                        + var8
                        + " ms"
                );
        }
    }

    private void deduplicateSimpleBakedModel(SimpleBakedModel par0) {
        ItemCameraTransforms var2 = par0.cameraTransforms;
        ItemCameraTransforms var3 = this.deduplicateTransforms(var2);
        if (var3 != var2) {
            par0.setCameraTransforms(var3);
        }

        this.deduplicateQuadList(par0.generalQuads);

        for (List var5 : par0.faceQuads) {
            this.deduplicateQuadList(var5);
        }

        if (par0.generalQuads instanceof ArrayList) {
            ((ArrayList)par0.generalQuads).trimToSize();
        }

        for (List var7 : par0.faceQuads) {
            if (var7 instanceof ArrayList) {
                ((ArrayList)var7).trimToSize();
            }
        }
    }

    private void deduplicateQuadList(List<BakedQuad> par0) {
        for (int var2 = 0; var2 < par0.size(); var2++) {
            BakedQuad var3 = (BakedQuad)par0.get(var2);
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

    private int[] deduplicateIntArray(int[] par0) {
        ModelDeduplicator.IntArrayKey var2 = new ModelDeduplicator.IntArrayKey(par0);
        int[] var3 = this.vertexDataCache.get(var2);
        if (var3 != null) {
            this.dedupedVertexArrays++;
            return var3;
        } else {
            this.vertexDataCache.put(var2, par0);
            return par0;
        }
    }

    private ItemCameraTransforms deduplicateTransforms(ItemCameraTransforms par0) {
        if (par0 == null) {
            return null;
        } else {
            ModelDeduplicator.TransformsKey var2 = new ModelDeduplicator.TransformsKey(par0);
            ItemCameraTransforms var3 = this.transformsCache.get(var2);
            if (var3 != null) {
                this.dedupedTransforms++;
                return var3;
            } else {
                this.transformsCache.put(var2, par0);
                return par0;
            }
        }
    }

    private <T extends ResourceLocation> T deduplicateRL(T par0) {
        if (par0 == null) {
            return null;
        } else {
            ResourceLocation var2 = this.resourceLocationCache.get(par0);
            if (var2 != null) {
                this.dedupedResourceLocations++;
                return (T)var2;
            } else {
                this.resourceLocationCache.put(par0, par0);
                return (T)par0;
            }
        }
    }

    private ModelResourceLocation deduplicateMRL(ModelResourceLocation par0) {
        ResourceLocation var2 = this.resourceLocationCache.get(par0);
        if (var2 != null) {
            this.dedupedResourceLocations++;
            return (ModelResourceLocation)var2;
        } else {
            this.resourceLocationCache.put(par0, par0);
            return par0;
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

        IntArrayKey(int[] par0) {
            this.data = par0;
        }

        @Override
        public int hashCode() {
            return Arrays.hashCode(this.data);
        }

        @Override
        public boolean equals(Object par0) {
            if (this == par0) {
                return true;
            } else {
                return !(par0 instanceof ModelDeduplicator.IntArrayKey)
                    ? false
                    : Arrays.equals(this.data, ((ModelDeduplicator.IntArrayKey)par0).data);
            }
        }
    }

    private static final class TransformsKey {
        final ItemCameraTransforms transforms;

        TransformsKey(ItemCameraTransforms par0) {
            this.transforms = par0;
        }

        private static int hashVec(Vector3f par0) {
            return (Float.floatToIntBits(par0.getX()) * 31 + Float.floatToIntBits(par0.getY())) * 31
                + Float.floatToIntBits(par0.getZ());
        }

        private static int hashTransform(ItemTransformVec3f par0) {
            return (hashVec(par0.rotation) * 31 + hashVec(par0.translation)) * 31 + hashVec(par0.scale);
        }

        @Override
        public int hashCode() {
            int var1 = 1;
            var1 = var1 * 31 + hashTransform(this.transforms.thirdPerson);
            var1 = var1 * 31 + hashTransform(this.transforms.firstPerson);
            var1 = var1 * 31 + hashTransform(this.transforms.head);
            var1 = var1 * 31 + hashTransform(this.transforms.gui);
            var1 = var1 * 31 + hashTransform(this.transforms.ground);
            return var1 * 31 + hashTransform(this.transforms.fixed);
        }

        @Override
        public boolean equals(Object par0) {
            if (this == par0) {
                return true;
            }

            if (!(par0 instanceof ModelDeduplicator.TransformsKey)) {
                return false;
            }

            ItemCameraTransforms var2 = ((ModelDeduplicator.TransformsKey)par0).transforms;
            return this.transforms.thirdPerson.equals(var2.thirdPerson)
                && this.transforms.firstPerson.equals(var2.firstPerson)
                && this.transforms.head.equals(var2.head)
                && this.transforms.gui.equals(var2.gui)
                && this.transforms.ground.equals(var2.ground)
                && this.transforms.fixed.equals(var2.fixed);
        }
    }
}
