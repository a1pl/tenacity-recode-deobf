package a.core.config;

import java.awt.Color;

public abstract class C114<T extends C41> implements C292 {
   private final T f643;
   public float x;
   public float y;
   public float width;
   public float height;
   public float alpha;
   public boolean typing;
   public float panelLimitY;
   public C179<Color, Color> clientColors;
   public Color settingRectColor;
   public Color textColor;
   public float countSize = 1.0F;

   public C114(T var1) {
      this.f643 = (T)var1;
   }

   public boolean isHoveringBox(int var1, int var2) {
      return C424.isHovering(this.x, this.y, this.width, this.height, var1, var2);
   }

   public boolean isClickable(float var1) {
      return var1 > this.panelLimitY && var1 < this.panelLimitY + 17.0F + C72.allowedClickGuiHeight;
   }

   public T getSetting() {
      return this.f643;
   }
}
