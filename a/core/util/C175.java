package a.core.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C175 {
   public final int C00Handshake;
   public final int C00PacketLoginStart;
   public final int C00PacketServerQuery;
   public final int C01PacketPing;
   public final int C0APacketAnimation;
   public final int C0BPacketEntityAction;
   public final int C0CPacketInput;
   public final int C0DPacketCloseWindow;
   public final int C0EPacketClickWindow;
   public final int C0FPacketConfirmTransaction;
   public final int C00PacketKeepAlive;
   public final int C01PacketChatMessage;
   public final int C02PacketUseEntity;
   public final int C03PacketPlayer;
   public final int C04PacketPlayerPosition;
   public final int C05PacketPlayerLook;
   public final int C06PacketPlayerPosLook;
   public final int C07PacketPlayerDigging;
   public final int C08PacketPlayerBlockPlacement;
   public final int C09PacketHeldItemChange;
   public final int C13PacketPlayerAbilities;
   public final int C14PacketTabComplete;
   public final int C15PacketClientSettings;
   public final int C16PacketClientStatus;
   public final int C17PacketCustomPayload;
   public final int C18PacketSpectate;
   public final int C19PacketResourcePackStatus;
   public final int S00PacketKeepAlive;
   public final int S2DPacketOpenWindow;
   public final int S2EPacketCloseWindow;
   public final int S2FPacketSetSlot;
   public final int S3FPacketCustomPayload;
   public final int S08PacketPlayerPosLook;
   public final int S09PacketHeldItemChange;
   public final int S12PacketEntityVelocity;
   public final int S27PacketExplosion;
   public final int S32PacketConfirmTransaction;
   private static int f1006;
   private transient int f1007;
   private static String[] f1008 = new String[18];

   public C175() {
      this.f1007 = 577201972 ^ f1006;
      this.C00Handshake = 0;
      this.C00PacketLoginStart = 1;
      this.C00PacketServerQuery = 2;
      this.C01PacketPing = 3;
      this.C0APacketAnimation = 36;
      this.C0BPacketEntityAction = 37;
      this.C0CPacketInput = 38;
      this.C0DPacketCloseWindow = 39;
      this.C0EPacketClickWindow = 4;
      this.C0FPacketConfirmTransaction = 5;
      this.C00PacketKeepAlive = 6;
      this.C01PacketChatMessage = 7;
      this.C02PacketUseEntity = 8;
      this.C03PacketPlayer = 9;
      this.C04PacketPlayerPosition = 10;
      this.C05PacketPlayerLook = 11;
      this.C06PacketPlayerPosLook = 12;
      this.C07PacketPlayerDigging = 13;
      this.C08PacketPlayerBlockPlacement = 14;
      this.C09PacketHeldItemChange = 15;
      this.C13PacketPlayerAbilities = 19;
      this.C14PacketTabComplete = 20;
      this.C15PacketClientSettings = 21;
      this.C16PacketClientStatus = 22;
      this.C17PacketCustomPayload = 23;
      this.C18PacketSpectate = 24;
      this.C19PacketResourcePackStatus = 25;
      this.S00PacketKeepAlive = 26;
      this.S2DPacketOpenWindow = 27;
      this.S2EPacketCloseWindow = 28;
      this.S2FPacketSetSlot = 29;
      this.S3FPacketCustomPayload = 30;
      this.S08PacketPlayerPosLook = 31;
      this.S09PacketHeldItemChange = 32;
      this.S12PacketEntityVelocity = 33;
      this.S27PacketExplosion = 34;
      this.S32PacketConfirmTransaction = 35;
   }

   public C94 newPlayerCapabilities() {
      int var4 = 234700052;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1877600416) {
         return new C94();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1194698614) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 182426987
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1877600416
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 232241900
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f1008[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1008[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-6194648514493616834L).nextInt();
      f1006 = -1775903300 ^ var3;
   }

   public static String dpulpnehwq(byte[] var0, byte[] var1, int var2) {
      byte[] var7 = Integer.toString(var2).getBytes();
      int var8 = 0;

      while (true) {
         int var16 = var0.length;
         if (var8 >= var16) {
            Charset var30 = StandardCharsets.UTF_16;
            return new String(var0, var30);
         }

         byte var19 = var0[var8];
         int var34 = var7.length;
         int var31 = var8 % var34;
         byte var27 = var7[var31];
         byte var21 = (byte)(var19 ^ var27);
         var0[var8] = var21;
         byte var22 = var0[var8];
         int var36 = var1.length;
         int var33 = var8 % var36;
         byte var29 = var1[var33];
         byte var24 = (byte)(var22 ^ var29);
         var0[var8] = var24;
         var8++;
      }
   }

   private static byte[] m906() {
      return new byte[]{112, 81, 90, 20, 78, 47, 112, 44, 99, 116};
   }
}
