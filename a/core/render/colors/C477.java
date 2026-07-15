package a.core.render.colors;

import java.util.HashMap;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.EntityLivingBase;

public abstract class C477 implements C387 {
   protected C411 colorWheel;
   private float f3074;
   private float f3075;
   private final String f3076;
   private static final HashMap<Class<? extends C477>, C477> f3077 = new HashMap<>();

   public C477(String var1) {
      this.f3076 = var1;
   }

   public void setColorWheel(C411 var1) {
      this.colorWheel = var1;
   }

   protected void renderPlayer2D(float var1, float var2, float var3, float var4, AbstractClientPlayer var5) {
      C258.startBlend();
      mc.getTextureManager().bindTexture(var5.getLocationSkin());
      Gui.drawScaledCustomSizeModalRect(var1, var2, 8.0F, 8.0F, 8.0F, 8.0F, var3, var4, 64.0F, 64.0F);
      C258.endBlend();
   }

   public abstract void render(float var1, float var2, float var3, EntityLivingBase var4);

   public abstract void renderEffects(float var1, float var2, float var3, boolean var4);

   public static C477 get(String var0) {
      return f3077.values().stream().filter(var1 -> var1.getName().equals(var0)).findFirst().orElse(null);
   }

   public static <T extends C477> T get(Class<T> var0) {
      return (T)f3077.get(var0);
   }

   public static void init() {
      f3077.put(C68.class, new C68());
      f3077.put(C1.class, new C1());
      f3077.put(C91.class, new C91());
      f3077.put(C199.class, new C199());
      f3077.put(C328.class, new C328());
      f3077.put(C405.class, new C405());
      f3077.put(C181.class, new C181());
      f3077.put(C334.class, new C334());
      f3077.put(C116.class, new C116());
      f3077.put(C440.class, new C440());
      f3077.put(C259.class, new C259());
   }

   public void setWidth(float var1) {
      this.f3074 = var1;
   }

   public void setHeight(float var1) {
      this.f3075 = var1;
   }

   public float getWidth() {
      return this.f3074;
   }

   public float getHeight() {
      return this.f3075;
   }

   public String getName() {
      return this.f3076;
   }
}
