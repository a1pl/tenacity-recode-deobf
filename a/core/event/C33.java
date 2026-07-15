package a.core.event;

import net.minecraft.tileentity.TileEntityChest;

public class C33 extends C121 {
   private final TileEntityChest f174;
   private final Runnable f175;

   public C33(TileEntityChest var1, Runnable var2) {
      this.f174 = var1;
      this.f175 = var2;
   }

   public TileEntityChest getEntity() {
      return this.f174;
   }

   public void drawChest() {
      this.f175.run();
   }
}
