package a.modules.impl.misc;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.server.S3APacketTabComplete;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C88 extends C72 {
   private static int f496;
   private transient int f497;
   private static byte[] f498 = m357();
   private static String[] f499 = new String[15];

   public C88() {
      int var7 = 1111518779;
      C16 var3 = C16.MISC;
      super("AntiTabComplete", var3, "prevents you from tab completing");
      m358(var7, 80062543);
      this.f497 = 1476891521 ^ f496;
   }

   @Override
   public void onPacketSendEvent(C56 var1) {
      int var8 = 584531306;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 381283153) {
         var8 = 1255870442;
         if (var1.getPacket() instanceof C14PacketTabComplete) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1457028946) {
               var8 = 1063245237;
               var1.cancel();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -83972695) {
                  return;
               }
            }
         } else {
            label44:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
                  case 17310734:
                  case 757820394:
                     return;
                  case 362406105:
                  default:
                     break label44;
                  case 742641217:
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1376518251) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (229142463 ^ var8)) {
            int var10000 = 1202188896 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 381283153 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1040274902 ^ var8)) {
               var10000 = 1102327383 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1457028946 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1243810543 ^ var8)) {
                  var10000 = 1386195930 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -83972695 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (516023333 ^ var8)) {
                     var10000 = 1308093391 ^ var8;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      int var8 = 829257502;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1955874575) {
         var8 = 79234836;
         if (!(var1.getPacket() instanceof S3APacketTabComplete)) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 633878688) {
            var8 = 1116758115;
            var1.cancel();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 344130330) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 344130330) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1094472057 ^ var8)) {
            int var10000 = 717525570 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 633878688 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (319569015 ^ var8)) {
               var10000 = 86669893 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1955874575 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (229392995 ^ var8)) {
                  var10000 = 1051579353 ^ var8;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   static {
      f499[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f499[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f499[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f499[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f499[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f499[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f499[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f499[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f499[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f499[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f499[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f499[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f499[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f499[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f499[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(-3115670871253616510L).nextInt();
      f496 = 492094348 ^ var3;
   }

   public static String nmgsvybeyz(byte[] var0, int var1) {
      byte[] var6 = Integer.toString(var1).getBytes();
      int var7 = 0;

      while (true) {
         int var15 = var0.length;
         if (var7 >= var15) {
            Charset var29 = StandardCharsets.UTF_16;
            return new String(var0, var29);
         }

         byte var18 = var0[var7];
         int var33 = var6.length;
         int var30 = var7 % var33;
         byte var26 = var6[var30];
         byte var20 = (byte)(var18 ^ var26);
         var0[var7] = var20;
         byte var21 = var0[var7];
         byte[] var27 = f498;
         int var35 = f498.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m357() {
      return new byte[]{
         117,
         12,
         1,
         10,
         79,
         95,
         33,
         11,
         47,
         84,
         110,
         104,
         124,
         111,
         92,
         126,
         92,
         58,
         111,
         44,
         90,
         127,
         77,
         72,
         101,
         121,
         49,
         121,
         119,
         66,
         5,
         16,
         44,
         30,
         88,
         77,
         109,
         121,
         21,
         28,
         6,
         1,
         18,
         43,
         5,
         82,
         31,
         79,
         113,
         43,
         109,
         81,
         96,
         65,
         124,
         58,
         36,
         95,
         118,
         52,
         39,
         50,
         19,
         17,
         38,
         60,
         123,
         38,
         66,
         99,
         94,
         48,
         17,
         84,
         34,
         54,
         61,
         3,
         105,
         117,
         106,
         39,
         98,
         58,
         73,
         16,
         6,
         12,
         122
      };
   }

   private static int m358(int var0, int var1) {
      return var0 ^ var1;
   }
}
