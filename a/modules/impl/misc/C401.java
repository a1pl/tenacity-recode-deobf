package a.modules.impl.misc;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C401 extends C72 {
   private int f2498;
   private static int f2499;
   private transient int f2500;
   private static String f2501 = ByteBuffer.wrap(m2574()).asCharBuffer().toString();
   private static String[] f2502 = new String[18];

   public C401() {
      int var7 = 2035755441;
      C16 var3 = C16.MISC;
      super("AntiDesync", var3, "pervents desync client side");
      m2575(var7, 890265416);
      this.f2500 = 861471912 ^ f2499;
   }

   @Override
   public void onPacketSendEvent(C56 var1) {
      int var12 = 62403900;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 499231200) {
         var12 = 1152327455;
         if (var1.getPacket() instanceof C09PacketHeldItemChange) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 628685050) {
               var12 = 86515550;
               int var9 = ((C09PacketHeldItemChange)var1.getPacket()).getSlotId();
               this.f2498 = var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 692124400) {
                  return;
               }
            }
         } else {
            label43:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                  case 85133539:
                  case 871426415:
                     return;
                  case 808196470:
                  default:
                     break label43;
                  case 1864825422:
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 628685050) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (964036982 ^ var12)) {
               int var10000 = 651953163 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -131388624 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (490938627 ^ var12)) {
                  var10000 = 445470525 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 692124400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (55957654 ^ var12)) {
                     var10000 = 1835403286 ^ var12;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 499231200) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 476205178);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var18 = 1627137022;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 132194291) {
         var18 = 461824482;
         int var5 = this.f2498;
         int var11 = mc.thePlayer.inventory.currentItem;
         if (var5 != var11) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -600371440) {
               var18 = 1570191785;
               int var7 = this.f2498;
               byte var12 = -1;
               if (var7 == var12) {
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -323367606) {
                  var18 = 1605985312;
                  int var15 = mc.thePlayer.inventory.currentItem;
                  C09PacketHeldItemChange var8 = new C09PacketHeldItemChange(var15);
                  C73.sendPacketNoEvent(var8);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -37019390) {
                     return;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -323367606) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (608788649 ^ var18)) {
                  int var10000 = 597907963 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -37019390 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1143658014 ^ var18)) {
                     var10000 = 1034714368 ^ var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -600371440 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1161647784 ^ var18)) {
                        var10000 = 1753693234 ^ var18;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 2080220202 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (7289528 ^ var18)) {
                           var10000 = 984235513 ^ var18;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         } else {
            m2575(var18, 1425626471);
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 132194291) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 728349809);

         throw new IllegalAccessException("double");
      }
   }

   static {
      f2502[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2502[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-9026260994002343032L).nextInt();
      f2499 = -1897172297 ^ var3;
   }

   public static String mbjcxhyajp(byte[] var0, int var1) {
      byte[] var8 = Integer.toString(var1).getBytes();
      byte var16 = var0[0];
      int var17 = var16 & 255;
      int var18 = var17 << 24;
      byte var39 = var0[1];
      int var40 = var39 & 255;
      int var41 = var40 << 16;
      int var19 = var18 | var41;
      byte var43 = var0[2];
      int var44 = var43 & 255;
      int var45 = var44 << 8;
      int var20 = var19 | var45;
      byte var47 = var0[3];
      int var48 = var47 & 255;
      int var9 = var20 | var48;
      byte var23 = var0[4];
      int var24 = var23 & 255;
      int var25 = var24 << 24;
      byte var53 = var0[5];
      int var54 = var53 & 255;
      int var55 = var54 << 16;
      int var26 = var25 | var55;
      byte var57 = var0[6];
      int var58 = var57 & 255;
      int var59 = var58 << 8;
      int var27 = var26 | var59;
      byte var61 = var0[7];
      int var62 = var61 & 255;
      int var10 = var27 | var62;
      String var29 = f2501;
      int var84 = var10 + var9;
      String var30 = var29.substring(var10, var84);
      Charset var64 = StandardCharsets.UTF_16BE;
      byte[] var11 = var30.getBytes(var64);
      int var12 = 0;

      while (true) {
         int var66 = var11.length;
         if (var12 >= var66) {
            Charset var91 = StandardCharsets.UTF_16BE;
            return new String(var11, var91);
         }

         byte var85 = var11[var12];
         int var93 = var8.length;
         int var92 = var12 % var93;
         byte var90 = var8[var92];
         byte var87 = (byte)(var85 ^ var90);
         var11[var12] = var87;
         var12++;
      }
   }

   private static byte[] m2574() {
      return new byte[0];
   }

   private static int m2575(int var0, int var1) {
      return var1 ^ var0;
   }
}
