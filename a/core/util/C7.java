package a.core.util;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.ViaPlatformLoader;
import com.viaversion.viaversion.api.platform.providers.ViaProviders;
import com.viaversion.viaversion.api.protocol.version.VersionProvider;
import com.viaversion.viaversion.bungee.providers.BungeeMovementTransmitter;
import com.viaversion.viaversion.protocols.base.BaseVersionProvider;
import com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.MovementTransmitterProvider;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C7 implements ViaPlatformLoader {
   private static int f1832;
   private transient int f1833;
   private static String[] f1834 = new String[18];

   public C7() {
      int var4 = 1709376635;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 90684749:
            case 1389968365:
               var4 = 122284270;
               this.f1833 = 557609082 ^ f1832;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
                     case 114642198:
                     case 253706624:
                        return;
                     case 1346156988:
                        break;
                     case 1797721792:
                     default:
                        throw new IllegalAccessException();
                  }
               }
            case 413662807:
               break;
            case 1850788187:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   public void load() {
      int var12 = 177190867;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1417526936) {
         var12 = 213177006;
         ViaProviders var5 = Via.getManager().getProviders();
         BungeeMovementTransmitter var3 = new BungeeMovementTransmitter();
         var5.use(MovementTransmitterProvider.class, var3);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1705416048) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1705416048) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 2011616347);

            throw new IllegalAccessException("double");
         }

         var12 = 336508042;
         ViaProviders var7 = Via.getManager().getProviders();
         BaseVersionProvider var9 = new BaseVersionProvider() {
            private static int f43;
            private transient int f44;
            private static String f45 = ByteBuffer.wrap(m17()).asCharBuffer().toString();
            private static String[] f46 = new String[18];

            {
               int var7x = 2136223474;
               m18(var7x, 238049745);
               var7x = 1902409507;
               this.f44 = 1907904991 ^ f43;
               m18(var7x, 1911688829);
            }

            public int getClosestServerProtocol(UserConnection var1) throws Exception {
               int var11 = 2143660260;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -30587101) {
                  var11 = 420835176;
                  if (!var1.isClientSide()) {
                     m18(var11, 406179682);
                     return super.getClosestServerProtocol(var1);
                  } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -928285888) {
                     return C28.getInstance().getVersion();
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 151322704) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 910338205
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -928285888
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1775760872
                     );

                     throw new IOException();
                  }
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -30587101) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 954370895);

                  throw new IOException("double");
               }
            }

            static {
               f46[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f46[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               int var3x = new Random(-8262596727745695422L).nextInt();
               f43 = -1590752548 ^ var3x;
            }

            public static String okbcplcjna(byte[] var0, int var1) {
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
               int var9x = var20 | var48;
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
               String var29 = f45;
               int var84 = var10 + var9x;
               String var30 = var29.substring(var10, var84);
               Charset var64 = StandardCharsets.UTF_16BE;
               byte[] var11 = var30.getBytes(var64);
               int var12x = 0;

               while (true) {
                  int var66 = var11.length;
                  if (var12x >= var66) {
                     Charset var89 = StandardCharsets.UTF_16BE;
                     return new String(var11, var89);
                  }

                  byte var86 = var11[var12x];
                  int var93 = var8.length;
                  int var92 = var12x % var93;
                  byte var91 = var8[var92];
                  byte var88 = (byte)(var86 ^ var91);
                  var11[var12x] = var88;
                  var12x++;
               }
            }

            private static byte[] m17() {
               return new byte[0];
            }

            private static int m18(int var0, int var1) {
               return var1 ^ var0;
            }
         };
         var7.use(VersionProvider.class, var9);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1602902960) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1417526936) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1216764411 ^ var12)) {
            int var10000 = 1075730627 ^ var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1602902960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (55695770 ^ var12)) {
               var10000 = 1074339739 ^ var12;
               throw new IllegalAccessException();
            }
         }
      }
   }

   public void unload() {
      int var3 = 1542690380;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -543378846) {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -543378846) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 204963055
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 244915714
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1398380240
         );

         throw new RuntimeException();
      }
   }

   static {
      f1834[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1834[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(5422297627838281182L).nextInt();
      f1832 = 159573958 ^ var3;
   }

   public static String yedafcgylw(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1733() {
      return new byte[]{
         5,
         89,
         52,
         72,
         2,
         69,
         121,
         86,
         103,
         37,
         59,
         32,
         65,
         2,
         122,
         46,
         21,
         33,
         16,
         45,
         64,
         113,
         15,
         57,
         27,
         83,
         11,
         94,
         94,
         78,
         36,
         61,
         89,
         76,
         20,
         2,
         49,
         7,
         38,
         96,
         121
      };
   }
}
