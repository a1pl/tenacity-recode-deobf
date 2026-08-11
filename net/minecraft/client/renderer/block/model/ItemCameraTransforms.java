package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.client.renderer.GlStateManager;

public class ItemCameraTransforms {
    public static final ItemCameraTransforms DEFAULT = new ItemCameraTransforms();
    public static float field_181690_b = 0.0F;
    public static float field_181691_c = 0.0F;
    public static float field_181692_d = 0.0F;
    public static float field_181693_e = 0.0F;
    public static float field_181694_f = 0.0F;
    public static float field_181695_g = 0.0F;
    public static float field_181696_h = 0.0F;
    public static float field_181697_i = 0.0F;
    public static float field_181698_j = 0.0F;
    public final ItemTransformVec3f thirdPerson;
    public final ItemTransformVec3f firstPerson;
    public final ItemTransformVec3f head;
    public final ItemTransformVec3f gui;
    public final ItemTransformVec3f ground;
    public final ItemTransformVec3f fixed;

    private ItemCameraTransforms() {
        this(
            ItemTransformVec3f.DEFAULT,
            ItemTransformVec3f.DEFAULT,
            ItemTransformVec3f.DEFAULT,
            ItemTransformVec3f.DEFAULT,
            ItemTransformVec3f.DEFAULT,
            ItemTransformVec3f.DEFAULT
        );
    }

    public ItemCameraTransforms(ItemCameraTransforms par0) {
        this.thirdPerson = par0.thirdPerson;
        this.firstPerson = par0.firstPerson;
        this.head = par0.head;
        this.gui = par0.gui;
        this.ground = par0.ground;
        this.fixed = par0.fixed;
    }

    public ItemCameraTransforms(
        ItemTransformVec3f par0,
        ItemTransformVec3f par1,
        ItemTransformVec3f par2,
        ItemTransformVec3f par3,
        ItemTransformVec3f par4,
        ItemTransformVec3f par5
    ) {
        this.thirdPerson = par0;
        this.firstPerson = par1;
        this.head = par2;
        this.gui = par3;
        this.ground = par4;
        this.fixed = par5;
    }

    public void applyTransform(ItemCameraTransforms.TransformType par0) {
        ItemTransformVec3f var2 = this.getTransform(par0);
        if (var2 != ItemTransformVec3f.DEFAULT) {
            GlStateManager.translate(
                var2.translation.x + field_181690_b,
                var2.translation.y + field_181691_c,
                var2.translation.z + field_181692_d
            );
            GlStateManager.rotate(var2.rotation.y + field_181694_f, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(var2.rotation.x + field_181693_e, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(var2.rotation.z + field_181695_g, 0.0F, 0.0F, 1.0F);
            GlStateManager.scale(
                var2.scale.x + field_181696_h, var2.scale.y + field_181697_i, var2.scale.z + field_181698_j
            );
        }
    }

    public ItemTransformVec3f getTransform(ItemCameraTransforms.TransformType par0) {
        switch (par0) {
            case THIRD_PERSON:
                return this.thirdPerson;
            case FIRST_PERSON:
                return this.firstPerson;
            case HEAD:
                return this.head;
            case GUI:
                return this.gui;
            case GROUND:
                return this.ground;
            case FIXED:
                return this.fixed;
            default:
                return ItemTransformVec3f.DEFAULT;
        }
    }

    public boolean func_181687_c(ItemCameraTransforms.TransformType par0) {
        return !this.getTransform(par0).equals(ItemTransformVec3f.DEFAULT);
    }

    static class Deserializer implements JsonDeserializer<ItemCameraTransforms> {
        public ItemCameraTransforms deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            JsonObject var4 = par0.getAsJsonObject();
            ItemTransformVec3f var5 = this.func_181683_a(par2, var4, "thirdperson");
            ItemTransformVec3f var6 = this.func_181683_a(par2, var4, "firstperson");
            ItemTransformVec3f var7 = this.func_181683_a(par2, var4, "head");
            ItemTransformVec3f var8 = this.func_181683_a(par2, var4, "gui");
            ItemTransformVec3f var9 = this.func_181683_a(par2, var4, "ground");
            ItemTransformVec3f var10 = this.func_181683_a(par2, var4, "fixed");
            return new ItemCameraTransforms(var5, var6, var7, var8, var9, var10);
        }

        private ItemTransformVec3f func_181683_a(JsonDeserializationContext par0, JsonObject par1, String par2) {
            return par1.has(par2)
                ? (ItemTransformVec3f)par0.deserialize(par1.get(par2), ItemTransformVec3f.class)
                : ItemTransformVec3f.DEFAULT;
        }
    }

    public enum TransformType {
        NONE,
        THIRD_PERSON,
        FIRST_PERSON,
        HEAD,
        GUI,
        GROUND,
        FIXED;
    }
}
