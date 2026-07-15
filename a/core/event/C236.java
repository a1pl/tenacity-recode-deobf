package a.core.event;

import net.minecraft.util.IChatComponent;

public class C236 extends C121 {
   public final byte type;
   public IChatComponent message;
   private final String f1347;

   public C236(byte var1, IChatComponent var2) {
      this.type = var1;
      this.message = var2;
      this.f1347 = var2.getUnformattedText();
   }

   public String getRawMessage() {
      return this.f1347;
   }
}
