package a.modules.impl.combat;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C310 extends C72 {
   private static int f1829;
   private transient int f1830;
   private static String[] f1831 = new String[13];

   public C310() {
      int var7 = 385390363;
      C16 var3 = C16.COMBAT;
      super("SuperKnockback", var3, "Makes the player your attacking take extra knockback");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
            case 209826364:
            case 1660979563:
               var7 = 1354872179;
               this.f1830 = 580370152 ^ f1829;
               var7 = m1732(var7, 2118228307);
               int var10000 = 487332231 ^ var7;
               return;
            case 521492644:
               break;
            case 609884702:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   @Override
   public void onAttackEvent(C286 var1) {
      int var25 = 413619659;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -986010024) {
         var25 = 30455434;
         if (var1.getTargetEntity() != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 243643472) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 243643472) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 618797511);

               throw new IOException("double");
            } else {
               label79: {
                  var25 = 216025930;
                  if (mc.thePlayer.isSprinting()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1728207440) {
                        break label79;
                     }

                     var25 = 1585631730;
                     EntityPlayerSP var13 = mc.thePlayer;
                     C0BPacketEntityAction.Action var4 = C0BPacketEntityAction.Action.STOP_SPRINTING;
                     C0BPacketEntityAction var9 = new C0BPacketEntityAction(var13, var4);
                     C73.sendPacketNoEvent(var9);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -199848046) {
                        break label79;
                     }

                     var25 = 1477269847;
                  } else {
                     var25 = 1477269847;
                  }

                  EntityPlayerSP var15 = mc.thePlayer;
                  C0BPacketEntityAction.Action var20 = C0BPacketEntityAction.Action.START_SPRINTING;
                  C0BPacketEntityAction var10 = new C0BPacketEntityAction(var15, var20);
                  C73.sendPacketNoEvent(var10);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1066743110) {
                     var25 ^= 1757871344;
                     EntityPlayerSP var17 = mc.thePlayer;
                     C0BPacketEntityAction.Action var21 = C0BPacketEntityAction.Action.STOP_SPRINTING;
                     C0BPacketEntityAction var11 = new C0BPacketEntityAction(var17, var21);
                     C73.sendPacketNoEvent(var11);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -2040713927) {
                        var25 = 1742811160 ^ var25;
                        EntityPlayerSP var19 = mc.thePlayer;
                        C0BPacketEntityAction.Action var22 = C0BPacketEntityAction.Action.START_SPRINTING;
                        C0BPacketEntityAction var12 = new C0BPacketEntityAction(var19, var22);
                        C73.sendPacketNoEvent(var12);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1185632774) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1185632774) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (1803753856 ^ var25));

                           int var33 = 1465687513 ^ var25;
                           throw new IllegalAccessException("double");
                        }

                        int var32 = 1478414697 ^ var25;
                        return;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1066743110) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (889174310 ^ var25)) {
                     int var10000 = 2033645164 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1728207440 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (864516339 ^ var25)) {
                        var10000 = 2023679473 ^ var25;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -199848046 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (503017903 ^ var25)) {
                           var10000 = 407291073 ^ var25;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -2040713927 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (296432018 ^ var25)) {
                              var10000 = 663195493 ^ var25;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 2040669872) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 701051713
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -986010024
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 2111991946
         );

         throw new RuntimeException("double");
      }
   }

   static {
      f1831[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f1831[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f1831[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f1831[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f1831[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f1831[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f1831[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f1831[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f1831[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f1831[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f1831[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f1831[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f1831[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(-5581568337472690983L).nextInt();
      f1829 = 667876655 ^ var3;
   }

   public static String txtckftfnz(byte[] var0, byte[] var1, int var2) {
      byte[] var9 = Integer.toString(var2).getBytes();
      int var10 = 0;

      while (true) {
         int var18 = var0.length;
         if (var10 >= var18) {
            Charset var6 = StandardCharsets.UTF_16;
            return new String(var0, var6);
         }

         byte var21 = var0[var10];
         int var34 = var9.length;
         int var31 = var10 % var34;
         byte var28 = var9[var31];
         byte var23 = (byte)(var21 ^ var28);
         var0[var10] = var23;
         byte var24 = var0[var10];
         int var36 = var1.length;
         int var33 = var10 % var36;
         byte var30 = var1[var33];
         byte var26 = (byte)(var24 ^ var30);
         var0[var10] = var26;
         var10++;
      }
   }

   private static byte[] m1731() {
      return new byte[]{
         35,
         126,
         104,
         100,
         89,
         20,
         95,
         6,
         46,
         119,
         3,
         102,
         9,
         106,
         99,
         42,
         18,
         72,
         125,
         98,
         82,
         11,
         32,
         77,
         81,
         33,
         107,
         78,
         59,
         104,
         94,
         3,
         47,
         38,
         31,
         29,
         106,
         15,
         93,
         91,
         73,
         105,
         120,
         83,
         40,
         105,
         102,
         61,
         62,
         95,
         16,
         63,
         8,
         74,
         58,
         26,
         47,
         23,
         48,
         25,
         120,
         90,
         18,
         89,
         67,
         121,
         92,
         111,
         113,
         35,
         100,
         40,
         53,
         66,
         37,
         110,
         121,
         21,
         95,
         127,
         26,
         24,
         78,
         37,
         118,
         13,
         26,
         114,
         16,
         119,
         48,
         96,
         127,
         122,
         48,
         75,
         63,
         11,
         50,
         124,
         80,
         75,
         127,
         62,
         44,
         50,
         89,
         116,
         78,
         88,
         116,
         41
      };
   }

   private static int m1732(int var0, int var1) {
      return var0 ^ var1;
   }
}
