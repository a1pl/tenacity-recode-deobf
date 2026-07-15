package a.modules.impl.misc;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C62 extends C72 {
   private static int f331;
   private transient int f332;
   private static byte[] f333 = m228();
   private static String[] f334 = new String[13];

   public C62() {
      int var7 = 1085306729;
      C16 var3 = C16.MISC;
      super("LightningTracker", var3, "detects lightning");
      m231(var7, 857032970);
      var7 = 1940209251;
      this.f332 = 1774675388 ^ f331;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
            case 1071994:
               var7 = 2124921235;
            case 1773912738:
               int var10000 = 1240295734 ^ var7;
               return;
            case 1040621054:
               break;
            case 2028576518:
            default:
               throw new IOException();
         }
      }
   }

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      int var37 = 1011119448;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -500979007) {
         var37 = 1128115037;
         if (!(var1.getPacket() instanceof S29PacketSoundEffect)) {
            m231(var37, 1262308657);
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 434985706) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 434985706) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1836860291);

            throw new IllegalAccessException("double");
         }

         var37 = 2074510667;
         S29PacketSoundEffect var6 = (S29PacketSoundEffect)var1.getPacket();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -583783845) {
            var37 = 1711095176;
            String var13 = var6.getSoundName();
            String var3 = vdsonemwyn(m229(), var37);
            if (!var13.equals(var3)) {
               m231(var37, 1845353444);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 803859523) {
               var37 = 147896899;
               String var15 = vdsonemwyn(m230(), var37);
               Object[] var18 = new Object[3];
               byte var4 = 0;
               Integer var24 = (int)var6.getX();
               var18[var4] = var24;
               byte var19 = 1;
               Integer var29 = (int)var6.getY();
               var18[var19] = var29;
               byte var20 = 2;
               Integer var34 = (int)var6.getZ();
               var18[var20] = var34;
               C129.print(String.format(var15, var18));
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1183175192) {
                  return;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -500979007) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (611248865 ^ var37)) {
            int var10000 = 1599928352 ^ var37;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1183175192 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1148247907 ^ var37)) {
               var10000 = 234243032 ^ var37;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 803859523 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1439602251 ^ var37)) {
                  var10000 = 823343532 ^ var37;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -583783845 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1294312873 ^ var37)) {
                     var10000 = 1517930424 ^ var37;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1074213728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (459487408 ^ var37)) {
                        var10000 = 1810670166 ^ var37;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f334[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f334[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f334[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f334[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f334[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f334[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f334[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f334[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f334[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f334[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f334[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f334[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f334[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(-4736796909455140398L).nextInt();
      f331 = -491711477 ^ var3;
   }

   public static String vdsonemwyn(byte[] var0, int var1) {
      byte[] var8 = Integer.toString(var1).getBytes();
      int var9 = 0;

      while (true) {
         int var17 = var0.length;
         if (var9 >= var17) {
            Charset var5 = StandardCharsets.UTF_16;
            return new String(var0, var5);
         }

         byte var20 = var0[var9];
         int var33 = var8.length;
         int var30 = var9 % var33;
         byte var27 = var8[var30];
         byte var22 = (byte)(var20 ^ var27);
         var0[var9] = var22;
         byte var23 = var0[var9];
         byte[] var28 = f333;
         int var35 = f333.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m228() {
      return new byte[]{15, 38, 109, 21, 56, 38, 69, 11, 33, 106, 78, 2, 56, 51, 65};
   }

   private static byte[] m229() {
      return new byte[]{
         -64,
         -18,
         92,
         69,
         8,
         114,
         112,
         88,
         22,
         53,
         127,
         80,
         9,
         108,
         113,
         66,
         19,
         114,
         34,
         121,
         23,
         23,
         58,
         113,
         90,
         3,
         55,
         97,
         4,
         18,
         62,
         99,
         92,
         10,
         8,
         107,
         112,
         82,
         22,
         41,
         127,
         91,
         9,
         102,
         113,
         83,
         19,
         46
      };
   }

   private static byte[] m230() {
      return new byte[]{
         -64,
         -19,
         90,
         97,
         1,
         121,
         125,
         85,
         24,
         51,
         122,
         65,
         0,
         100,
         119,
         94,
         31,
         58,
         36,
         107,
         17,
         93,
         50,
         115,
         82,
         18,
         59,
         125,
         7,
         19,
         55,
         124,
         91,
         89,
         1,
         122,
         116,
         91,
         22,
         114,
         119,
         85,
         0,
         126,
         120,
         30,
         18,
         114,
         45,
         36,
         16,
         14,
         50,
         52,
         91,
         90,
         53,
         37,
         10,
         4,
         55,
         51,
         84,
         4,
         12,
         52,
         125,
         65,
         23,
         123
      };
   }

   private static int m231(int var0, int var1) {
      return var0 ^ var1;
   }
}
