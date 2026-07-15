package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C16PacketClientStatus implements Packet<INetHandlerPlayServer> {
   private C16PacketClientStatus.EnumState status;

   public C16PacketClientStatus() {
   }

   public C16PacketClientStatus(C16PacketClientStatus.EnumState var1) {
      this.status = var1;
   }

   @Override
   public void readPacketData(PacketBuffer var1) throws IOException {
      this.status = var1.readEnumValue(C16PacketClientStatus.EnumState.class);
   }

   @Override
   public void writePacketData(PacketBuffer var1) throws IOException {
      var1.writeEnumValue(this.status);
   }

   public void processPacket(INetHandlerPlayServer var1) {
      var1.processClientStatus(this);
   }

   public C16PacketClientStatus.EnumState getStatus() {
      return this.status;
   }

   @Override
   public int getID() {
      return 22;
   }

   public static enum EnumState {
      PERFORM_RESPAWN(0),
      REQUEST_STATS(1),
      OPEN_INVENTORY_ACHIEVEMENT(2);

      private final int id;

      private EnumState(int var3) {
         this.id = var3;
      }

      public int getId() {
         return this.id;
      }
   }
}
