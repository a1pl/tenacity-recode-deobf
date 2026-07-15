package a.modules.impl.misc;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.network.play.client.C16PacketClientStatus;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C350 extends C72 {
   private static int f2153;
   private transient int f2154;
   private static String f2155 = ByteBuffer.wrap(m2190()).asCharBuffer().toString();
   private static String[] f2156 = new String[15];

   @Override
   public void onTickEvent(C320 var1) {
      int var11 = 285713480;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2009259456) {
         var11 = 1723543867;
         if (mc.thePlayer != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 903449051) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1292605573) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1945136234
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 903449051
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 315351455
               );

               throw new IllegalAccessException("double");
            }

            var11 = 590016472;
            if (!mc.thePlayer.isDead) {
               m2191(var11, 1433690935);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 425164481) {
               var11 = 809971072;
               C16PacketClientStatus.EnumState var3 = C16PacketClientStatus.EnumState.PERFORM_RESPAWN;
               C16PacketClientStatus var8 = new C16PacketClientStatus(var3);
               C73.sendPacketNoEvent(var8);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2110166015) {
                  return;
               }
            }
         } else {
            label59:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                  case 118147545:
                  case 735077449:
                     return;
                  case 254068220:
                     break;
                  case 726612481:
                  default:
                     break label59;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -2110166015) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (2029749158 ^ var11)) {
               int var10000 = 1773809897 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 425164481 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (614217891 ^ var11)) {
                  var10000 = 1245198559 ^ var11;
                  throw new IllegalAccessException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -2009259456) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1545608354);

         throw new IOException("double");
      }
   }

   public C350() {
      int var7 = 1495403205;
      C16 var3 = C16.MISC;
      super("AutoRespawn", var3, "automatically respawn");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
            case 212971007:
            case 1943499139:
               this.f2154 = 1456954784 ^ f2153;
               return;
            case 576315925:
            default:
               throw new IOException();
            case 1837881645:
         }
      }
   }

   static {
      f2156[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f2156[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f2156[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f2156[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f2156[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f2156[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f2156[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f2156[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f2156[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f2156[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f2156[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f2156[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f2156[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f2156[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f2156[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(5538142792785084360L).nextInt();
      f2153 = 1886823330 ^ var3;
   }

   public static String bbwaiudscj(byte[] var0, int var1) {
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
      String var29 = f2155;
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

   private static byte[] m2190() {
      return new byte[0];
   }

   private static int m2191(int var0, int var1) {
      return var1 ^ var0;
   }
}
