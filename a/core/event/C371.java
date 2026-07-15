package a.core.event;

import net.minecraft.network.Packet;

public class C371 extends C121 {
   private Packet<?> f2268;

   public C371(Packet<?> var1) {
      this.f2268 = var1;
   }

   public Packet<?> getPacket() {
      return this.f2268;
   }

   public void setPacket(Packet<?> var1) {
      this.f2268 = var1;
   }

   public int getPacketID() {
      return this.getPacket().getID();
   }
}
