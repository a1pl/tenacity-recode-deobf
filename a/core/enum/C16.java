package a.core.enum;

public enum C16 {
   COMBAT("Combat", "c"),
   MOVEMENT("Movement", "f"),
   RENDER("Render", "d"),
   PLAYER("Player", "e"),
   EXPLOIT("Exploit", "a"),
   MISC("Misc", "b"),
   SCRIPTS("Scripts", "g");

   public final String name;
   public final String icon;
   public final int posX;
   public final boolean expanded;
   private final C431 f66 = new C431();
   private final C356 f67;
   public int posY = 20;

   private C16(String var3, String var4) {
      this.name = var3;
      this.icon = var4;
      this.posX = 20 + C72.categoryCount * 120;
      this.f67 = new C356(this.posX, this.posY);
      this.expanded = true;
      C72.categoryCount++;
   }

   public C431 getScroll() {
      return this.f66;
   }

   public C356 getDrag() {
      return this.f67;
   }
}
