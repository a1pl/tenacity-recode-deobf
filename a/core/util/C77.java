package a.core.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class C77 extends C450 {
   private final C190 f390;
   private final boolean f391 = false;
   public C148 expandAnim2;
   C431 settingScroll = new C431();
   private List<C72> f392;
   private List<C137> f393;
   private String f394 = " ";
   private C431 f395;
   private C137 f396;
   private HashMap<C72, C277> f397;
   private boolean f398 = false;

   public C77(C190 var1) {
      this.f390 = var1;
   }

   @Override
   public void initGui() {
      this.expandAnim2 = new C324(300, 1.0, C155.FORWARDS);
      this.expandAnim2.setDirection(C155.BACKWARDS);
      this.f393 = new ArrayList<>();
      this.f392 = C359.INSTANCE.getModuleCollection().getModules();
      if (this.f397 == null) {
         this.f397 = new HashMap<>();

         for (C72 var2 : C359.INSTANCE.getModuleCollection().getModules()) {
            this.f397.put(var2, new C277(var2));
         }
      }
   }

   @Override
   public void keyTyped(char var1, int var2) {
      this.f393.forEach(var2x -> var2x.keyTyped(var1, var2));
      if (this.f396 != null) {
         this.f397.get(this.f396.module).keyTyped(var1, var2);
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.f396 = null;
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.f393.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      if (this.f396 != null) {
         this.f397.get(this.f396.module).mouseClicked(var1, var2, var3);
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      this.f393.forEach(var3x -> var3x.mouseReleased(var1, var2, var3));
      if (this.f396 != null) {
         this.f397.get(this.f396.module).mouseReleased(var1, var2, var3);
      }
   }
}
