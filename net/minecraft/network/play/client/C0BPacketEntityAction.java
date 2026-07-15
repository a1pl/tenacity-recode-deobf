package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0BPacketEntityAction implements Packet<INetHandlerPlayServer> {
   private int entityID;
   private C0BPacketEntityAction.Action action;
   private int auxData;

   public C0BPacketEntityAction() {
   }

   public C0BPacketEntityAction(Entity var1, C0BPacketEntityAction.Action var2) {
      this(var1, var2, 0);
   }

   public C0BPacketEntityAction(Entity var1, C0BPacketEntityAction.Action var2, int var3) {
      this.entityID = var1.getEntityId();
      this.action = var2;
      this.auxData = var3;
   }

   @Override
   public void readPacketData(PacketBuffer var1) throws IOException {
      this.entityID = var1.readVarIntFromBuffer();
      this.action = var1.readEnumValue(C0BPacketEntityAction.Action.class);
      this.auxData = var1.readVarIntFromBuffer();
   }

   @Override
   public void writePacketData(PacketBuffer var1) throws IOException {
      var1.writeVarIntToBuffer(this.entityID);
      var1.writeEnumValue(this.action);
      var1.writeVarIntToBuffer(this.auxData);
   }

   public void processPacket(INetHandlerPlayServer var1) {
      var1.processEntityAction(this);
   }

   public C0BPacketEntityAction.Action getAction() {
      return this.action;
   }

   public int getAuxData() {
      return this.auxData;
   }

   @Override
   public int getID() {
      return 1;
   }

   public static enum Action {
      START_SNEAKING(0),
      STOP_SNEAKING(1),
      STOP_SLEEPING(2),
      START_SPRINTING(3),
      STOP_SPRINTING(4),
      RIDING_JUMP(5),
      OPEN_INVENTORY(6);

      private final int id;

      private Action(int var3) {
         this.id = var3;
      }

      public int getId() {
         return this.id;
      }
   }
}
