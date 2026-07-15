package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C287 implements C387 {
   private static int f1701;
   private transient int f1702;
   private static String[] f1703 = new String[15];

   public C287() {
      int var4 = 102365560;
      super();
      m1501(var4, 58779562);
      var4 = 93920978;
      this.f1702 = 1777945047 ^ f1701;
      m1501(var4, 1198778173);
   }

   public static boolean isMoving() {
      int var18 = 1682498363;
      if (mc.thePlayer == null) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 575085019) {
            return false;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 575085019) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1189888301);

            throw new RuntimeException("double");
         }
      } else {
         label125: {
            var18 = 1336535339;
            float var6 = mc.thePlayer.movementInput.moveForward;
            if (var6 == 0.0F) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 2102348122) {
                  break label125;
               }

               var18 = 158058551;
               float var11 = mc.thePlayer.movementInput.moveStrafe;
               if (var11 == 0.0F) {
                  var18 = m1501(var18, 1726233440);
                  byte var14 = (byte)(1871704919 ^ var18);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 2088737467) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 2088737467) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1816968408 ^ var18)) {
                           int var23 = 897453684 ^ var18;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1461266090 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (434151515 ^ var18)) {
                              var23 = 1451792839 ^ var18;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1549446719 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (911319372 ^ var18)) {
                                 var23 = 1974672693 ^ var18;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  int var10000 = 627890050 ^ var18;
                  return (boolean)var14;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1264468408) {
                  break label125;
               }

               var18 = 1478382765;
            } else {
               label118:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                     case 173636714:
                        var18 = 1478382765;
                        break label118;
                     case 774045065:
                        break;
                     case 808610565:
                        break label118;
                     case 1870010242:
                     default:
                        break label125;
                  }
               }
            }

            byte var31 = (byte)(1478382764 ^ var18);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1057839766) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1057839766) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != (1599453572 ^ var18));

               int var30 = 1166349478 ^ var18;
               throw new RuntimeException("double");
            }

            var18 = m1501(var18, 33398668);

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18) != 237568108) {
                  throw null;
               }

               throw new IllegalAccessException();
            } catch (IllegalAccessException var19) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var18)) {
                  case -820094710:
                     var18 = m1501(var18, 577810482);
                     break;
                  case -134603928:
                     var18 = 1701591166 ^ var18;
                     break;
                  default:
                     throw new IllegalAccessException("Error in hash");
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -593766245) {
               m1501(var18, 829448134);
               return (boolean)var31;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1264468408) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (839827792 ^ var18)) {
               int var26 = 1140295056 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 2102348122 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1128961073 ^ var18)) {
                  var26 = 767501156 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -134603928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (452589402 ^ var18)) {
                     var26 = 2145911303 ^ var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -593766245 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1344231355 ^ var18)) {
                        var26 = 1629252615 ^ var18;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean isMoving1() {
      int var20 = 1079014929;
      if (!mc.gameSettings.keyBindRight.isKeyDown()) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 42184842) {
            var20 = 2135441992;
            if (mc.gameSettings.keyBindLeft.isKeyDown()) {
               var20 = m1501(var20, 1762689495);
               return (boolean)((byte)(374915998 ^ var20));
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -96333245) {
               var20 = 2101772463;
               if (!mc.gameSettings.keyBindForward.isKeyDown()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -365689477) {
                     var20 = 15797307;
                     if (!mc.gameSettings.keyBindBack.isKeyDown()) {
                        var20 = m1501(var20, 1624102666);
                        return (boolean)((byte)(1614601009 ^ var20));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 126378456) {
                        var20 = 374915999;
                        return (boolean)((byte)(374915998 ^ var20));
                     }
                  }
               } else {
                  label72:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                        case 45671445:
                           var20 = 374915999;
                           return (boolean)((byte)(374915998 ^ var20));
                        case 288832400:
                        default:
                           break label72;
                        case 486133379:
                           return (boolean)((byte)(374915998 ^ var20));
                        case 1358129714:
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 31906187) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (396165017 ^ var20)) {
                  int var10000 = 306716570 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 126378456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1234275188 ^ var20)) {
                     var10000 = 1755454989 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1295639304 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (809039822 ^ var20)) {
                        var10000 = 419230591 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -96333245 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (721172581 ^ var20)) {
                           var10000 = 1480171199 ^ var20;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -365689477 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1314828168 ^ var20)) {
                              var10000 = 2025186834 ^ var20;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         label87:
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
               case 211526800:
                  var20 = 374915999;
                  return (boolean)((byte)(374915998 ^ var20));
               case 321044291:
                  break;
               case 351267751:
               default:
                  break label87;
               case 1402795227:
                  return (boolean)((byte)(374915998 ^ var20));
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 42184842) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1471248624);

      throw new RuntimeException("double");
   }

   public static float getMoveYaw(float var0) {
      int var58 = 933877638;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1118913487) {
         var58 = 1263558049;
         double var8 = mc.thePlayer.posX;
         double var39 = mc.thePlayer.lastTickPosX;
         double var3 = var8 - var39;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 1518529802) {
            var58 = 1767843678;
            double var14 = mc.thePlayer.posZ;
            double var43 = mc.thePlayer.lastTickPosZ;
            double var5 = var14 - var43;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 1257847539) {
               var58 = 798311277;
               if (var3 != 0.0) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 2091522921) {
                     var58 = 1542383207;
                     if (var5 != 0.0) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -545836230) {
                           var58 = 300071003;
                           double var26 = -var3;
                           double var28 = Math.atan2(var26, var5);
                           double var52 = MathHelper.PI2;
                           double var30 = var28 + var52;
                           double var55 = MathHelper.PI2;
                           var0 = (float)Math.toDegrees(var30 % var55);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1894399272) {
                              return var0;
                           }
                        }
                     } else {
                        label67:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var58)) {
                              case 35554697:
                              case 1036621615:
                                 return var0;
                              case 149070984:
                              default:
                                 break label67;
                              case 1056731729:
                           }
                        }
                     }
                  }
               } else {
                  label76:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var58)) {
                        case 204545334:
                        case 490212348:
                           return var0;
                        case 944206961:
                           break;
                        case 1996843861:
                        default:
                           break label76;
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 739023825) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (854115517 ^ var58)) {
            int var10000 = 129052000 ^ var58;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1894399272 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1401995832 ^ var58)) {
               var10000 = 489203682 ^ var58;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 2091522921 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1146927723 ^ var58)) {
                  var10000 = 613972590 ^ var58;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 1257847539 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (477571248 ^ var58)) {
                     var10000 = 2019255493 ^ var58;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 1518529802 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (432228481 ^ var58)) {
                        var10000 = 2007433407 ^ var58;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1118913487 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (507387118 ^ var58)) {
                           var10000 = 1085005150 ^ var58;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -545836230 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (867149594 ^ var58)) {
                              var10000 = 1099085788 ^ var58;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void setSpeed(double var0, float var2, double var3, double var5) {
      int var16 = 436880427;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -799923880) {
         var16 = 2054197227;
         m1498(null, var0, var2, var3, var5);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -746291365) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1285334592) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1737623357
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -746291365
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1781614540
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -799923880) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1036365111);

         throw new IOException("double");
      }
   }

   public static void setSpeedHypixel(C303 var0, float var1, float var2) {
      int var38;
      label134: {
         label122: {
            var38 = 1282531596;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1670318178) {
               var38 = 309156571;
               float var7 = 1.0F - var2;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1821714728) {
                  break label122;
               }

               var38 = 526785517;
               if (mc.thePlayer.onGround) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -80683160) {
                     var38 = 76159209;
                     setSpeed(var1);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 609273672) {
                        label115:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                              case 71398352:
                                 var38 = 1092299492;
                                 break label115;
                              case 452121059:
                              default:
                                 break label122;
                              case 459712973:
                                 break label115;
                              case 2130885775:
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 237298178) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var37) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                              case -1731364143:
                                 var38 = 1496565173 ^ var38;
                                 break;
                              case 148461346:
                                 var38 = 724647947 ^ var38;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1364416379) {
                           int var10000 = 1760778441 ^ var38;
                           return;
                        }
                        break label134;
                     }
                  }
               } else {
                  var38 = 892532939;
                  EntityPlayerSP var16 = mc.thePlayer;
                  double var20 = var16.motionX;
                  double var30 = var2;
                  double var22 = var20 * var30;
                  var16.motionX = var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1449671079) {
                     break label134;
                  }

                  var38 = 327560303;
                  EntityPlayerSP var18 = mc.thePlayer;
                  double var24 = var18.motionZ;
                  double var33 = var2;
                  double var26 = var24 * var33;
                  var18.motionZ = var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1674484872) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 148461346) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1065472560
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1674484872
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1109826208
                     );

                     throw new IllegalAccessException("double");
                  }

                  var38 = 894816782;
                  float var29 = var1 * var7;
                  var0.setFriction(var29);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1431400335) {
                     return;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 609273672) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (931608904 ^ var38)) {
                  int var40 = 302433696 ^ var38;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -80683160 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (160911356 ^ var38)) {
                     var40 = 1025071082 ^ var38;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1670318178 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (984916682 ^ var38)) {
                        var40 = 1880020361 ^ var38;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1731364143 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1660130672 ^ var38)) {
                           var40 = 1262124588 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1431400335 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1927845376 ^ var38)) {
                              var40 = 196613759 ^ var38;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1821714728) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1667454883 ^ var38));

         int var48 = 1453649013 ^ var38;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 382308656) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2069236131 ^ var38)) {
            int var45 = 738870900 ^ var38;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1449671079 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (263010759 ^ var38)) {
               var45 = 1125615518 ^ var38;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1364416379 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (453794952 ^ var38)) {
                  var45 = 1757917953 ^ var38;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   public static void setSpeed(double var0) {
      int var20 = 156499955;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1251999640) {
         var20 = 80560657;
         float var8 = mc.thePlayer.rotationYaw;
         double var12 = mc.thePlayer.movementInput.moveStrafe;
         double var17 = mc.thePlayer.movementInput.moveForward;
         setSpeed(var0, var8, var12, var17);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 644485256) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 644485256) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1065024529);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -259333696) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 894409082
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1251999640
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 2081400803
         );

         throw new IllegalAccessException();
      }
   }

   public static void setSpeed(C194 var0, double var1, float var3, double var4, double var6) {
      int var17 = 748300640;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1691437825) {
         var17 = 485312950;
         m1498(var0, var1, var3, var4, var6);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -412463696) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -412463696) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1360651433);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1255878192) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 527881202
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1691437825
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 648723024
         );

         throw new IOException();
      }
   }

   public static void setSpeed(C194 var0, double var1) {
      int var22 = 1092025365;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 146268330) {
         var22 = 162564053;
         float var10 = mc.thePlayer.rotationYaw;
         double var14 = mc.thePlayer.movementInput.moveStrafe;
         double var19 = mc.thePlayer.movementInput.moveForward;
         setSpeed(var0, var1, var10, var14, var19);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1300512424) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1300512424) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 906576527);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 146268330) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1253757086
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2015152919
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 108109269
         );

         throw new IllegalAccessException();
      }
   }

   public static double getBaseMoveSpeed() {
      int var66 = 1994064936;
      double var13 = mc.thePlayer.capabilities.getWalkSpeed();
      double var8 = var13 * 2.873;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -1227349693) {
         label67: {
            var66 = 369297176;
            EntityPlayerSP var18 = mc.thePlayer;
            Potion var1 = Potion.moveSlowdown;
            if (var18.isPotionActive(var1)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -1340589888) {
                  break label67;
               }

               var66 = 461950203;
               EntityPlayerSP var48 = mc.thePlayer;
               Potion var7 = Potion.moveSlowdown;
               int var50 = var48.getActivePotionEffect(var7).getAmplifier();
               byte var61 = 1;
               double var52 = var50 + var61;
               double var42 = 0.2 * var52;
               double var36 = 1.0 + var42;
               var8 /= var36;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -599365672) {
                  break label67;
               }

               var66 = 790117209;
            } else {
               var66 = m1501(var66, 958086209);
            }

            EntityPlayerSP var25 = mc.thePlayer;
            Potion var33 = Potion.moveSpeed;
            if (var25.isPotionActive(var33) == (790117209 ^ var66)) {
               m1501(var66, 1148845297);
               return var8;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 2025970377) {
               var66 ^= 1917590902;
               EntityPlayerSP var55 = mc.thePlayer;
               Potion var62 = Potion.moveSpeed;
               int var57 = var55.getActivePotionEffect(var62).getAmplifier();
               byte var63 = (byte)(1565795886 ^ var66);
               double var59 = var57 + var63;
               double var46 = 0.2 * var59;
               double var40 = 1.0 + var46;
               var8 *= var40;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -358534790) {
                  int var72 = 909500807 ^ var66;
                  return var8;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 1527659843) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (305098006 ^ var66)) {
               int var10000 = 1597420638 ^ var66;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -1340589888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (819696306 ^ var66)) {
                  var10000 = 858508405 ^ var66;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -599365672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (2031309553 ^ var66)) {
                     var10000 = 1041176526 ^ var66;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -358534790 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (927534373 ^ var66)) {
                        var10000 = 643235628 ^ var66;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 2025970377 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1348530425 ^ var66)) {
                           var10000 = 1794758364 ^ var66;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -1227349693) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 1405049032);

         throw new IllegalAccessException("double");
      }
   }

   public static void sendFlyingCapabilities(boolean var0, boolean var1) {
      int var12 = 963696970;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -880358831) {
         var12 = 696016498;
         PlayerCapabilities var2 = new PlayerCapabilities();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1273164689) {
            var12 = 1133556933;
            var2.isFlying = var0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 478520874) {
               var12 = 505642166;
               var2.allowFlying = var1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -249829968) {
                  var12 = 131088634;
                  C13PacketPlayerAbilities var7 = new C13PacketPlayerAbilities(var2);
                  C73.sendPacketNoEvent(var7);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1048709072) {
                     return;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1048709072) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (990305165 ^ var12)) {
                     int var10000 = 1092464841 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1243378226 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (914955141 ^ var12)) {
                        var10000 = 156030390 ^ var12;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -249829968 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (132242737 ^ var12)) {
                           var10000 = 1441024788 ^ var12;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 478520874) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1102269877);

               throw new IllegalAccessException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1273164689) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 2140719782);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -880358831) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 504482838);

         throw new IOException("double");
      }
   }

   public static double getBaseMoveSpeed2() {
      int var69;
      label157: {
         label156: {
            label160: {
               var69 = 712464316;
               double var12 = mc.thePlayer.capabilities.getWalkSpeed();
               double var43;
               if (mc.thePlayer.isSprinting()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1404747233) {
                     break label160;
                  }

                  var69 = 1768399992;
                  var43 = 2.873;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1262298051) {
                     break label157;
                  }

                  label151:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69)) {
                        case 205039567:
                           var69 = 364794082;
                           break label151;
                        case 521493887:
                           break;
                        case 1362401772:
                           break label151;
                        case 1668750186:
                        default:
                           break label156;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69) != 169912587) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var70) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var69)) {
                        case -1376614640:
                           var69 ^= 1590313466;
                           break;
                        case 597680952:
                           var69 ^= 1325919615;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1537247426) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1376614640) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (581178098 ^ var69)) {
                              int var10000 = 1682451704 ^ var69;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1537247426 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (996306324 ^ var69)) {
                                 var10000 = 2045132231 ^ var69;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  label144:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69)) {
                        case 36743786:
                           var69 ^= 407549290;
                        case 1548843096:
                           break label144;
                        case 1847299721:
                           break;
                        case 2007222603:
                        default:
                           break label160;
                     }
                  }
               } else {
                  var69 = m1501(var69, 1066379692);
                  var43 = 2.215;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1345851264) {
                     break label160;
                  }

                  var69 ^= 1187404386;
               }

               double var7 = var12 * var43;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1711987822) {
                  break label156;
               }

               var69 ^= 1110577955;
               EntityPlayerSP var17 = mc.thePlayer;
               Potion var1 = Potion.moveSlowdown;
               if (var17.isPotionActive(var1) != (286046033 ^ var69)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -2006599032) {
                     break label157;
                  }

                  var69 ^= 1877906603;
                  EntityPlayerSP var51 = mc.thePlayer;
                  Potion var6 = Potion.moveSlowdown;
                  int var53 = var51.getActivePotionEffect(var6).getAmplifier();
                  byte var64 = (byte)(2128749563 ^ var69);
                  double var55 = var53 + var64;
                  double var45 = 0.2 * var55;
                  double var37 = 1.0 + var45;
                  var7 /= var37;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -149872685) {
                     break label156;
                  }

                  var69 ^= 1417884933;
               } else {
                  var69 = m1501(var69, 997040558);
               }

               EntityPlayerSP var24 = mc.thePlayer;
               Potion var32 = Potion.moveSpeed;
               if (var24.isPotionActive(var32) == (711005951 ^ var69)) {
                  m1501(var69, 1565777964);
                  return var7;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1393080313) {
                  var69 = 465936612 ^ var69;
                  EntityPlayerSP var58 = mc.thePlayer;
                  Potion var65 = Potion.moveSpeed;
                  int var60 = var58.getActivePotionEffect(var65).getAmplifier();
                  byte var66 = (byte)(832878106 ^ var69);
                  double var62 = var60 + var66;
                  double var49 = 0.2 * var62;
                  double var41 = 1.0 + var49;
                  var7 *= var41;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1926909735) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1926909735) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (1901899715 ^ var69));

                     int var77 = 300842391 ^ var69;
                     throw new IOException("double");
                  }

                  int var76 = 1184252104 ^ var69;
                  return var7;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1393080313) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (2102784352 ^ var69)) {
                  int var80 = 935901818 ^ var69;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1404747233 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (692225268 ^ var69)) {
                     var80 = 921980933 ^ var69;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1181239653 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (347041224 ^ var69)) {
                        var80 = 420778404 ^ var69;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1345851264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1530858319 ^ var69)) {
                           var80 = 1020270831 ^ var69;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -149872685) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1855329325 ^ var69)) {
               int var78 = 2143293803 ^ var69;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1711987822 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1910225331 ^ var69)) {
                  var78 = 1502559030 ^ var69;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 597680952) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (166445322 ^ var69)) {
            int var73 = 466471017 ^ var69;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -2006599032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1615158048 ^ var69)) {
               var73 = 847196367 ^ var69;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1262298051 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (935888736 ^ var69)) {
                  var73 = 1747947479 ^ var69;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   public static double getBaseMoveSpeedStupid() {
      int var33 = 216985920;
      double var9 = 0.2873;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1735887360) {
         var33 = 1449255942;
         EntityPlayerSP var12 = mc.thePlayer;
         Potion var2 = Potion.moveSpeed;
         if (!var12.isPotionActive(var2)) {
            m1501(var33, 443854525);
            return var9;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1290854350) {
            var33 = 336388600;
            EntityPlayerSP var24 = mc.thePlayer;
            Potion var8 = Potion.moveSpeed;
            int var26 = var24.getActivePotionEffect(var8).getAmplifier();
            byte var30 = 1;
            double var28 = var26 + var30;
            double var22 = 0.2 * var28;
            double var20 = 1.0 + var22;
            var9 = 0.2873 * var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1603858496) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1603858496) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1892752623);

               throw new IOException("double");
            }

            return var9;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1290854350) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (77474550 ^ var33)) {
            int var10000 = 1078066957 ^ var33;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1621775834 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (514966548 ^ var33)) {
               var10000 = 1960322396 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1735887360 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (859182699 ^ var33)) {
                  var10000 = 1533086979 ^ var33;
                  throw new IOException();
               }
            }
         }
      }
   }

   public static boolean isOnGround(double var0) {
      int var22 = 1205099887;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1050864506) {
         var22 = 1669784562;
         WorldClient var11 = mc.theWorld;
         EntityPlayerSP var15 = mc.thePlayer;
         AxisAlignedBB var17 = mc.thePlayer.getEntityBoundingBox();
         double var19 = -var0;
         AxisAlignedBB var18 = var17.offset(0.0, var19, 0.0);
         if (!var11.getCollidingBoundingBoxes(var15, var18).isEmpty()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 473374611) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 473374611) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1244861699
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1023396706
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1243764619
               );

               throw new IOException("double");
            }

            var22 = 628376625;
            boolean var14 = true;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 732045705) {
               var22 = m1501(var22, 426496773);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 75303147) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var23) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                     case -520308319:
                        var22 = m1501(var22, 656042520);
                        break;
                     case 1023396706:
                        var22 = 1553597504 ^ var22;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -667948704) {
                  int var10000 = 1887908123 ^ var22;
                  return var14;
               }
            }
         } else {
            var22 = 153605907;
            boolean var31 = false;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1228847256) {
               return var31;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1228847256) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1937078756 ^ var22)) {
            int var26 = 1941251785 ^ var22;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1544970683 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1480229291 ^ var22)) {
               var26 = 1918744272 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -667948704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (86768433 ^ var22)) {
                  var26 = 1526102695 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1050864506 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1987832022 ^ var22)) {
                     var26 = 1277564726 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 732045705 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (764733638 ^ var22)) {
                        var26 = 951244061 ^ var22;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   public static float getSpeed() {
      int var17 = 1896480395;
      if (mc.thePlayer != null) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -2008026021) {
            var17 = 1337592433;
            if (mc.theWorld == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 2110804874) {
                  return 0.0F;
               }
            } else {
               label48:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                     case 94074311:
                     default:
                        break label48;
                     case 175651712:
                     case 1989748805:
                        double var7 = mc.thePlayer.motionX;
                        double var14 = mc.thePlayer.motionZ;
                        return (float)Math.hypot(var7, var14);
                     case 1209199757:
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 2110804874) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1782335164 ^ var17)) {
               int var10000 = 528872946 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -2008026021 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (672988342 ^ var17)) {
                  var10000 = 528631435 ^ var17;
                  throw new IOException();
               }
            }
         }
      } else {
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
               case 184757284:
               case 1349756641:
                  return 0.0F;
               case 232586242:
               default:
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1686417386) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1710579762);

                  throw new IOException("double");
               case 1439456805:
            }
         }
      }
   }

   public static float getMaxFallDist() {
      int var18;
      label107: {
         var18 = 1134420773;
         int var4 = mc.thePlayer.getMaxFallHeight();
         EntityPlayerSP var7 = mc.thePlayer;
         Potion var2 = Potion.jump;
         if (!var7.isPotionActive(var2)) {
            var18 = m1501(var18, 811434359);
            byte var25 = (byte)(1941987922 ^ var18);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1643965805) {
               int var24 = 1806265530 ^ var18;
               return var4 + var25;
            }
         } else {
            label100: {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 485431594) {
                  break label107;
               }

               var18 = 858482795;
               EntityPlayerSP var10 = mc.thePlayer;
               Potion var14 = Potion.jump;
               int var12 = var10.getActivePotionEffect(var14).getAmplifier();
               byte var15 = 1;
               int var13 = var12 + var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1722072231) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1018661056) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1525717942
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1722072231
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1526307764
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1760595898
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 62777063
                  );

                  throw new RuntimeException();
               }

               label93:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                     case 52701540:
                        var18 = 1293816311;
                        break label93;
                     case 113770401:
                     default:
                        break label100;
                     case 1538756785:
                        break;
                     case 1651816059:
                        break label93;
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18) != 90836944) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var19) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var18)) {
                     case 445484752:
                        var18 = m1501(var18, 1296814437);
                        break;
                     case 1760595898:
                        var18 = 50622792 ^ var18;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1892877818) {
                  break label107;
               }

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                     case 122901864:
                        int var10000 = 1450405463 ^ var18;
                        return var4 + var13;
                     case 946530243:
                        return var4 + var13;
                     case 1454223862:
                     default:
                        break label107;
                     case 1694524060:
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1643965805) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != (1764833945 ^ var18));

         int var23 = 1608575992 ^ var18;
         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1892877818) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (558520572 ^ var18)) {
            int var21 = 1410716815 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 485431594 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (2068479224 ^ var18)) {
               var21 = 622993979 ^ var18;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private static void m1498(C194 var0, double var1, float var3, double var4, double var6) {
      int var155 = 544064884;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 57551777) {
         label681: {
            label739: {
               label679: {
                  label748: {
                     label749: {
                        label674: {
                           label673: {
                              label672: {
                                 label671: {
                                    label670: {
                                       label669: {
                                          label668: {
                                             label667: {
                                                label666: {
                                                   label742: {
                                                      label750: {
                                                         var155 = 737135428;
                                                         if (var6 != 0.0) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1602116129) {
                                                               break label674;
                                                            }

                                                            var155 = 1044575186;
                                                            if (var4 > 0.0) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -233333103) {
                                                                  break label668;
                                                               }

                                                               var155 = 1156390298;
                                                               float var113;
                                                               if (var6 > 0.0) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 661187794) {
                                                                     break label671;
                                                                  }

                                                                  var155 = 103620669;
                                                                  var113 = -45.0F;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 828965352) {
                                                                     break label739;
                                                                  }

                                                                  label632:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155)) {
                                                                        case 97142804:
                                                                           var155 = 1983857745;
                                                                           break label632;
                                                                        case 357565845:
                                                                           break;
                                                                        case 1415340000:
                                                                           break label632;
                                                                        case 1483906279:
                                                                        default:
                                                                           break label681;
                                                                     }
                                                                  }

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155) != 85647971) {
                                                                        throw null;
                                                                     }

                                                                     throw new IllegalAccessException();
                                                                  } catch (IllegalAccessException var161) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var155)) {
                                                                        case -1309007221:
                                                                           var155 ^= 443537635;
                                                                           break;
                                                                        case 1078255283:
                                                                           var155 ^= 72877924;
                                                                           break;
                                                                        default:
                                                                           throw new IOException("Error in hash");
                                                                     }
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1652876691) {
                                                                     break label681;
                                                                  }

                                                                  var155 = m1501(var155, 1331842274);
                                                               } else {
                                                                  var155 = 431470171;
                                                                  var113 = 45.0F;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -843205928) {
                                                                     break label670;
                                                                  }

                                                                  var155 = 590532688;
                                                               }

                                                               var3 += var113;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 429294209) {
                                                                  break label673;
                                                               }

                                                               label624:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155)) {
                                                                     case 66004447:
                                                                        break;
                                                                     case 70406313:
                                                                        var155 ^= 218529382;
                                                                        break label624;
                                                                     case 129664899:
                                                                     default:
                                                                        break label667;
                                                                     case 607649640:
                                                                        break label624;
                                                                  }
                                                               }

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155) != 159793084) {
                                                                     throw null;
                                                                  }

                                                                  throw new IllegalAccessException();
                                                               } catch (IllegalAccessException var160) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var155)) {
                                                                     case 1159638880:
                                                                        var155 = 639215666 ^ var155;
                                                                        break;
                                                                     case 1906667953:
                                                                        var155 = 9360360 ^ var155;
                                                                        break;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1976823537) {
                                                                  break label681;
                                                               }

                                                               var155 = m1501(var155, 1417415804);
                                                            } else {
                                                               var155 = 1910513956;
                                                               if (var4 < 0.0) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -1895757533) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -1895757533) {
                                                                        }
                                                                     } while (
                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1149127501
                                                                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1078255283
                                                                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1480230146
                                                                     );

                                                                     throw new RuntimeException("double");
                                                                  }

                                                                  var155 = 1292983642;
                                                                  float var112;
                                                                  if (var6 > 0.0) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1753934546) {
                                                                        break label748;
                                                                     }

                                                                     var155 = 45345125;
                                                                     var112 = 45.0F;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 362761000) {
                                                                        break label674;
                                                                     }

                                                                     label644:
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155)) {
                                                                           case 42510461:
                                                                              var155 = 1756670203;
                                                                           case 1255712818:
                                                                              break label644;
                                                                           case 1383754361:
                                                                              break;
                                                                           case 2010265025:
                                                                           default:
                                                                              break label668;
                                                                        }
                                                                     }

                                                                     try {
                                                                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155) != 182349778) {
                                                                           throw null;
                                                                        }

                                                                        throw new IOException();
                                                                     } catch (IOException var159) {
                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var155)) {
                                                                           case 710623649:
                                                                              var155 = 1684896225 ^ var155;
                                                                              break;
                                                                           case 1168459739:
                                                                              var155 = m1501(var155, 697481518);
                                                                              break;
                                                                           default:
                                                                              throw new RuntimeException("Error in hash");
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 154177194) {
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 154177194) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != (695726776 ^ var155));

                                                                           int var10000 = 1293873137 ^ var155;
                                                                           throw new IllegalAccessException("double");
                                                                        }

                                                                        var155 = m1501(var155, 413397359);
                                                                     }
                                                                  } else {
                                                                     var155 = 372292514;
                                                                     var112 = -45.0F;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -1316627184) {
                                                                        break label679;
                                                                     }

                                                                     var155 = 1501946042;
                                                                  }

                                                                  var3 += var112;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -869333550) {
                                                                     break label739;
                                                                  }

                                                                  var155 ^= 591630616;
                                                               } else {
                                                                  label658:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155)) {
                                                                        case 211956181:
                                                                           var155 = 2059825570;
                                                                        case 996415242:
                                                                           break label658;
                                                                        case 1400934562:
                                                                           break;
                                                                        case 2005909616:
                                                                        default:
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1906667953) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1602137883);

                                                                           throw new RuntimeException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            var4 = 0.0;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -701264621) {
                                                               break label749;
                                                            }

                                                            var155 ^= 1374155456;
                                                            double var215;
                                                            if (((var215 = var6 - 0.0) == 0.0 ? 0 : (var215 < 0.0 ? -1 : 1)) > (723616610 ^ var155)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1493965585) {
                                                                  break label668;
                                                               }

                                                               var155 ^= 674534563;
                                                               var6 = 1.0;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 413711880) {
                                                                  break label666;
                                                               }

                                                               var155 = m1501(var155, 1681256608);

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155) != 131049323) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var158) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var155)) {
                                                                     case 956775179:
                                                                        var155 = 1322446067 ^ var155;
                                                                        break;
                                                                     case 1014356744:
                                                                        var155 = m1501(var155, 779923699);
                                                                        break;
                                                                     default:
                                                                        throw new RuntimeException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1334860945) {
                                                                  break label739;
                                                               }

                                                               label614:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155)) {
                                                                     case 21290904:
                                                                        var155 ^= 1841817109;
                                                                     case 437201299:
                                                                        break label614;
                                                                     case 1778858788:
                                                                     default:
                                                                        break label749;
                                                                     case 1876192850:
                                                                  }
                                                               }
                                                            } else {
                                                               label607:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155)) {
                                                                     case 59819436:
                                                                        var155 ^= 622789517;
                                                                        break label607;
                                                                     case 701401284:
                                                                        break;
                                                                     case 1195114644:
                                                                     default:
                                                                        break label671;
                                                                     case 1509301971:
                                                                        break label607;
                                                                  }
                                                               }

                                                               double var216;
                                                               if (((var216 = var6 - 0.0) == 0.0 ? 0 : (var216 < 0.0 ? -1 : 1)) < (238977263 ^ var155)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1911818104) {
                                                                     break label748;
                                                                  }

                                                                  var155 ^= 2042486889;
                                                                  var6 = -1.0;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -1139080141) {
                                                                     break label750;
                                                                  }

                                                                  var155 ^= 867601665;
                                                               } else {
                                                                  var155 ^= 1242262888;
                                                               }
                                                            }
                                                         } else {
                                                            var155 = 1144384903;
                                                         }

                                                         double var217;
                                                         if (((var217 = var4 - 0.0) == 0.0 ? 0 : (var217 < 0.0 ? -1 : 1)) > (1144384903 ^ var155)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 565144634) {
                                                               break label742;
                                                            }

                                                            var155 = 124467005 ^ var155;
                                                            var4 = 1.0;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 452384210) {
                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 452384210) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1748871177 ^ var155)) {
                                                                     int var211 = 1565412299 ^ var155;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 1014356744
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (498149621 ^ var155)) {
                                                                        var211 = 1887989125 ^ var155;
                                                                        throw new IllegalAccessException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            var155 = m1501(var155, 19723332);

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155) != 12417406) {
                                                                  throw null;
                                                               }

                                                               throw new IOException();
                                                            } catch (IOException var157) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var155)) {
                                                                  case -334564838:
                                                                     var155 = m1501(var155, 1003059393);
                                                                     break;
                                                                  case 328300530:
                                                                     var155 = 607815804 ^ var155;
                                                                     break;
                                                                  default:
                                                                     throw new RuntimeException("Error in hash");
                                                               }
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 843396115) {
                                                               break label672;
                                                            }

                                                            label589:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155)) {
                                                                  case 103589075:
                                                                     var155 ^= 1800687089;
                                                                  case 844059372:
                                                                     break label589;
                                                                  case 1079683675:
                                                                     break;
                                                                  case 1719496714:
                                                                  default:
                                                                     break label679;
                                                               }
                                                            }
                                                         } else {
                                                            label598:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155)) {
                                                                  case 69744640:
                                                                     var155 ^= 636405304;
                                                                  case 72534478:
                                                                     double var218;
                                                                     if (((var218 = var4 - 0.0) == 0.0 ? 0 : (var218 < 0.0 ? -1 : 1)) < (1641753535 ^ var155)) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 249126395) {
                                                                           break label668;
                                                                        }

                                                                        var155 = 702616874 ^ var155;
                                                                        var4 = -1.0;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1104278698) {
                                                                           break label667;
                                                                        }

                                                                        var155 = 1160173030 ^ var155;
                                                                        break label598;
                                                                     } else {
                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155)) {
                                                                              case 228115737:
                                                                                 var155 ^= 1825030348;
                                                                                 break label598;
                                                                              case 258839362:
                                                                              default:
                                                                                 break label750;
                                                                              case 291073905:
                                                                                 break;
                                                                              case 380600413:
                                                                                 break label598;
                                                                           }
                                                                        }
                                                                     }
                                                                  case 1043534270:
                                                                     break;
                                                                  case 1195732210:
                                                                  default:
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 328300530) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != (2065055341 ^ var155));

                                                                     int var181 = 683488969 ^ var155;
                                                                     throw new RuntimeException("double");
                                                               }
                                                            }
                                                         }

                                                         double var18 = Math.cos(Math.toRadians(var3 + 90.0F));
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 1759992728) {
                                                            var155 ^= 1487980577;
                                                            double var20 = Math.sin(Math.toRadians(var3 + 90.0F));
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -1386145134) {
                                                               break label666;
                                                            }

                                                            var155 = 325098202 ^ var155;
                                                            double var62 = var6 * var1;
                                                            double var64 = var62 * var18;
                                                            double var126 = var4 * var1;
                                                            double var128 = var126 * var20;
                                                            double var22 = var64 + var128;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 912641090) {
                                                               break label667;
                                                            }

                                                            var155 = 868695493 ^ var155;
                                                            double var70 = var6 * var1;
                                                            double var72 = var70 * var20;
                                                            double var136 = var4 * var1;
                                                            double var138 = var136 * var18;
                                                            double var24 = var72 - var138;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -1470356885) {
                                                               break label668;
                                                            }

                                                            var155 ^= 1441829902;
                                                            if (var0 == null) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 131629593) {
                                                                  break label671;
                                                               }

                                                               var155 ^= 809469018;
                                                               EntityPlayerSP var80 = mc.thePlayer;
                                                               var80.motionX = var22;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -2044419896) {
                                                                  break label672;
                                                               }

                                                               var155 = 541351077 ^ var155;
                                                               EntityPlayerSP var82 = mc.thePlayer;
                                                               var82.motionZ = var24;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -2079963679) {
                                                                  break label673;
                                                               }

                                                               var155 = 185463608 ^ var155;

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155) != 56727746) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var156) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var155)) {
                                                                     case -597042143:
                                                                        var155 = 82321560 ^ var155;
                                                                        break;
                                                                     case -2340896:
                                                                        var155 = m1501(var155, 547263456);
                                                                        break;
                                                                     default:
                                                                        throw new IllegalAccessException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -81209119) {
                                                                  int var189 = 651367325 ^ var155;
                                                                  return;
                                                               }
                                                               break label669;
                                                            }

                                                            label564:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var155)) {
                                                                  case 266751866:
                                                                     var155 ^= 2000968533;
                                                                     break label564;
                                                                  case 1250637968:
                                                                  default:
                                                                     break label666;
                                                                  case 1300011861:
                                                                     break label564;
                                                                  case 1982983365:
                                                               }
                                                            }

                                                            var0.setX(var22);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -1107666766) {
                                                               var155 = 2092336740 ^ var155;
                                                               var0.setZ(var24);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 1481534353) {
                                                                  int var186 = 851428851 ^ var155;
                                                                  return;
                                                               }
                                                               break label670;
                                                            }
                                                            break label669;
                                                         }
                                                         break label742;
                                                      }

                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -1139080141) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != (347435128 ^ var155));

                                                      int var182 = 1693878272 ^ var155;
                                                      throw new IOException("double");
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 565144634) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1516283600 ^ var155)) {
                                                         int var213 = 1191024447 ^ var155;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 1759992728
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (41326993 ^ var155)) {
                                                            var213 = 2010449372 ^ var155;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -334564838) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (460493508 ^ var155)) {
                                                      int var205 = 346251047 ^ var155;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 413711880
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1717097497 ^ var155)) {
                                                         var205 = 52891730 ^ var155;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -1386145134
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (318206767 ^ var155)) {
                                                            var205 = 1989151006 ^ var155;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -1309007221
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1542118027 ^ var155)) {
                                                               var205 = 825988908 ^ var155;
                                                               throw new IllegalAccessException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1168459739) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1716795051 ^ var155)) {
                                                   int var200 = 1883335576 ^ var155;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 1104278698
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (2055449160 ^ var155)) {
                                                      var200 = 1019837623 ^ var155;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 912641090
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (364323072 ^ var155)) {
                                                         var200 = 918776323 ^ var155;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -844086264
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (339414915 ^ var155)) {
                                                            var200 = 1061284162 ^ var155;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 1159638880
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (917530229 ^ var155)) {
                                                               var200 = 1951882510 ^ var155;
                                                               throw new RuntimeException();
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1493965585) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (219670991 ^ var155)) {
                                                int var196 = 1447680313 ^ var155;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 249126395
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (970354271 ^ var155)) {
                                                   var196 = 1868745394 ^ var155;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -233333103
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (211825968 ^ var155)) {
                                                      var196 = 851520399 ^ var155;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -1470356885
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1644330084 ^ var155)) {
                                                         var196 = 2019452849 ^ var155;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -1107666766) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (839352759 ^ var155)) {
                                             int var187 = 1167293623 ^ var155;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -81209119
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1298179904 ^ var155)) {
                                                var187 = 1513630098 ^ var155;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1481534353) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1145623677 ^ var155)) {
                                          int var184 = 1563344748 ^ var155;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -843205928
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1741751319 ^ var155)) {
                                             var184 = 391347812 ^ var155;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 131629593) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (97833834 ^ var155)) {
                                       int var194 = 430487675 ^ var155;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 661187794
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (750868683 ^ var155)) {
                                          var194 = 982490962 ^ var155;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -2044419896) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (13249193 ^ var155)) {
                                    int var209 = 360063621 ^ var155;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 843396115
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1345483613 ^ var155)) {
                                       var209 = 2094079167 ^ var155;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 710623649) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (2145452169 ^ var155)) {
                                 int var190 = 1895385374 ^ var155;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 429294209
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1923459706 ^ var155)) {
                                    var190 = 422058097 ^ var155;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -2079963679
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1984863148 ^ var155)) {
                                       var190 = 2006958014 ^ var155;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 956775179
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (817499716 ^ var155)) {
                                          var190 = 1542069009 ^ var155;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -2340896) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1616129024 ^ var155)) {
                              int var178 = 1891391836 ^ var155;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 1602116129 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1886991786 ^ var155)
                                 )
                               {
                                 var178 = 1130798674 ^ var155;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 362761000
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (994340395 ^ var155)) {
                                    var178 = 2015500488 ^ var155;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -701264621) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != (1886921121 ^ var155));

                     int var175 = 943898432 ^ var155;
                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1753934546) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1130777866 ^ var155)) {
                        int var173 = 445568619 ^ var155;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 1911818104 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (158447740 ^ var155)) {
                           var173 = 882187701 ^ var155;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != -1316627184) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != (1362035693 ^ var155));

               int var183 = 1553531106 ^ var155;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 828965352) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1979435635 ^ var155)) {
                  int var170 = 1951749399 ^ var155;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 1334860945 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1128378842 ^ var155)) {
                     var170 = 1814305942 ^ var155;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == -869333550 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1895365800 ^ var155)) {
                        var170 = 868519807 ^ var155;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1976823537) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (1652786543 ^ var155)) {
               int var176 = 2122165340 ^ var155;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == 1652876691 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) == (596524093 ^ var155)) {
                  var176 = 739698982 ^ var155;
                  throw new RuntimeException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 57551777) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var155) != 1532669251);

         throw new IOException("double");
      }
   }

   public static void strafe(double var0) {
      int var26;
      label66: {
         var26 = 1451360663;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1274016582) {
            var26 = 1385051972;
            if (isMoving()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1804486110) {
                  break label66;
               }

               var26 = 203531893;
               EntityPlayerSP var8 = mc.thePlayer;
               double var11 = Math.cos(m1499());
               double var13 = var11 * var0;
               var8.motionZ = var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1628255144) {
                  break label66;
               }

               var26 = 1690521044;
               EntityPlayerSP var10 = mc.thePlayer;
               double var19 = -Math.sin(m1499());
               double var21 = var19 * var0;
               var10.motionX = var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 639266467) {
                  return;
               }
            } else {
               label58:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                     case 88978591:
                     case 267639197:
                        return;
                     case 676231076:
                        break;
                     case 1197889920:
                     default:
                        break label58;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -2090775639) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (389636520 ^ var26)) {
               int var10000 = 1345684777 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1274016582 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (366608025 ^ var26)) {
                  var10000 = 1690512195 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 639266467 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (676217571 ^ var26)) {
                     var10000 = 743573778 ^ var26;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1804486110) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1376869699 ^ var26)) {
            int var29 = 1925626723 ^ var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1628255144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1241825263 ^ var26)) {
               var29 = 1869002891 ^ var26;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public static void strafe() {
      int var3 = 368030607;
      strafe(speed());
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -1350722440) {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1589062512) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 171417495
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -1350722440
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 933906790
         );

         throw new IllegalAccessException();
      }
   }

   public static double speed() {
      double var3 = mc.thePlayer.motionX;
      double var8 = mc.thePlayer.motionZ;
      return Math.hypot(var3, var8);
   }

   private static double m1499() {
      int var79 = 1844852797;
      float var4 = mc.thePlayer.getRealYaw();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1873920491) {
         label535: {
            label584: {
               label585: {
                  label532: {
                     label531: {
                        label530: {
                           label560: {
                              var79 = 1340035962;
                              float var5 = mc.thePlayer.moveForward;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 2130353106) {
                                 var79 = 1493280576;
                                 float var6 = mc.thePlayer.moveStrafing;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -938657278) {
                                    var79 = 914236787;
                                    double var7 = var4;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1276040295) {
                                       break label560;
                                    }

                                    var79 = 1639812817;
                                    label526:
                                    if (var5 != 0.0F) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 233600651) {
                                          break label531;
                                       }

                                       var79 = 1909575210;
                                       if (var6 > 0.0F) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1903267501) {
                                             break label531;
                                          }

                                          var79 = 1406391252;
                                          double var64;
                                          if (var5 > 0.0F) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1633771870) {
                                                break label535;
                                             }

                                             var79 = 1019976150;
                                             var64 = -45.0;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -430125391) {
                                                break label530;
                                             }

                                             label489:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                   case 81362367:
                                                      break label489;
                                                   case 97142469:
                                                      var79 = 1248259118;
                                                      break label489;
                                                   case 1176673596:
                                                      break;
                                                   case 1792725702:
                                                   default:
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1396138354) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 647604925);

                                                      throw new RuntimeException("double");
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 2565119) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var84) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                   case -913342384:
                                                      var79 = m1501(var79, 389509888);
                                                      break;
                                                   case 1396138354:
                                                      var79 = m1501(var79, 1147170596);
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1882462288) {
                                                break label530;
                                             }

                                             label434:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                   case 187470821:
                                                      var79 ^= 1637353936;
                                                      break label434;
                                                   case 631631165:
                                                   default:
                                                      break label531;
                                                   case 830265247:
                                                      break;
                                                   case 1745941928:
                                                      break label434;
                                                }
                                             }
                                          } else {
                                             label497:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                   case 40516025:
                                                      var79 = 584657658;
                                                   case 317096011:
                                                      break label497;
                                                   case 946136743:
                                                      break;
                                                   case 1652438604:
                                                   default:
                                                      break label584;
                                                }
                                             }

                                             var64 = 45.0;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 382293969) {
                                                break label585;
                                             }

                                             var79 ^= 1296539680;
                                          }

                                          var7 += var64;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 2096387795) {
                                             break label531;
                                          }

                                          var79 = 663337535 ^ var79;

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 195864236) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var83) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                case -1165318887:
                                                   var79 = m1501(var79, 1560604423);
                                                   break;
                                                case 1085900586:
                                                   var79 = 574786369 ^ var79;
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1387126051) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1387126051) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (1865798521 ^ var79));

                                                int var98 = 903589264 ^ var79;
                                                throw new IllegalAccessException("double");
                                             }

                                             var79 = m1501(var79, 114301495);
                                          }
                                       } else {
                                          label521:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                case 210112160:
                                                   var79 = 8636294;
                                                   break label521;
                                                case 230735269:
                                                   break;
                                                case 520188423:
                                                   break label521;
                                                case 2011277534:
                                                default:
                                                   break label532;
                                             }
                                          }

                                          float var132;
                                          if (((var132 = var6 - 0.0F) == 0.0F ? 0 : (var132 < 0.0F ? -1 : 1)) < (8636294 ^ var79)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 69090352) {
                                                break label526;
                                             }

                                             var79 = 952626317 ^ var79;
                                             double var72;
                                             float var133;
                                             if (((var133 = var5 - 0.0F) == 0.0F ? 0 : (var133 < 0.0F ? -1 : 1)) <= (943991563 ^ var79)) {
                                                var79 = m1501(var79, 509537051);
                                                var72 = -45.0;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 819331201) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 819331201) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (912726627 ^ var79));

                                                   int var103 = 1835152813 ^ var79;
                                                   throw new RuntimeException("double");
                                                }

                                                var79 = 274889577 ^ var79;
                                             } else {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1038002087) {
                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1038002087) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (542259193 ^ var79)) {
                                                         int var100 = 1896256648 ^ var79;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -113027806
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1384583782 ^ var79)) {
                                                            var100 = 1026669949 ^ var79;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                var79 = 2118308151 ^ var79;
                                                var72 = 45.0;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 808964578) {
                                                   break label531;
                                                }

                                                label510:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                      case 30103595:
                                                      default:
                                                         break label585;
                                                      case 128828114:
                                                         var79 ^= 806613549;
                                                      case 343267181:
                                                         break label510;
                                                      case 800244664:
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 80267701) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var85) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                      case -1655556854:
                                                         var79 = 1147470860 ^ var79;
                                                         break;
                                                      case -1331150709:
                                                         var79 = 1641695932 ^ var79;
                                                         break;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1099295384) {
                                                   break label560;
                                                }

                                                var79 = m1501(var79, 565705172);
                                             }

                                             var7 += var72;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1278878775) {
                                                break label532;
                                             }

                                             var79 ^= 1526536938;
                                          } else {
                                             var79 = m1501(var79, 1812358677);
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1680673947) {
                                          break label530;
                                       }

                                       var79 ^= 1234589691;
                                       double var62;
                                       float var134;
                                       if (((var134 = var5 - 0.0F) == 0.0F ? 0 : (var134 < 0.0F ? -1 : 1)) < (622065256 ^ var79)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 681554753) {
                                             break label526;
                                          }

                                          var79 ^= 1265058942;
                                          var62 = 180.0;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1940230323) {
                                             break label530;
                                          }

                                          var79 = m1501(var79, 828168370);

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 140382645) {
                                                throw null;
                                             }

                                             throw new IOException();
                                          } catch (IOException var81) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                case -113027806:
                                                   var79 = 674032952 ^ var79;
                                                   break;
                                                case 866986761:
                                                   var79 = 1366369021 ^ var79;
                                                   break;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1205584669) {
                                             break label530;
                                          }

                                          var79 ^= 1211036091;
                                       } else {
                                          var79 = 1629618388 ^ var79;
                                          var62 = 0.0;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 563066338) {
                                             break label560;
                                          }

                                          var79 = 2065399963 ^ var79;
                                       }

                                       var7 += var62;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -111955655) {
                                          break label530;
                                       }

                                       label456:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                             case 174226369:
                                                var79 ^= 405861219;
                                                break label456;
                                             case 598874929:
                                                break;
                                             case 880863565:
                                             default:
                                                break label530;
                                             case 1017970037:
                                                break label456;
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 197346601) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var80) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                             case -880637087:
                                                var79 = m1501(var79, 1542266761);
                                                break;
                                             case 953428513:
                                                var79 ^= 1166527393;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 350910251) {
                                          m1501(var79, 1730870642);
                                          return Math.toRadians(var7);
                                       }
                                       break label584;
                                    } else {
                                       var79 = 324478873;
                                       if (var6 > 0.0F) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1699136312) {
                                             var79 = 710630619;
                                             var7 -= 90.0;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1390077657) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1390077657) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 800322701);

                                                throw new IOException("double");
                                             }

                                             var79 = 1485141204;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 193120991) {
                                                   throw null;
                                                }

                                                throw new RuntimeException();
                                             } catch (RuntimeException var82) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                   case -1003772254:
                                                      var79 = m1501(var79, 2046956147);
                                                      break;
                                                   case -465295807:
                                                      var79 = 1183487675;
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 339424569) {
                                                int var10000 = 657511728 ^ var79;
                                                return Math.toRadians(var7);
                                             }
                                             break label535;
                                          }
                                       } else {
                                          label463:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                case 91803631:
                                                   var79 = 1939150296;
                                                case 627978593:
                                                   float var135;
                                                   if (((var135 = var6 - 0.0F) == 0.0F ? 0 : (var135 < 0.0F ? -1 : 1)) >= (1939150296 ^ var79)) {
                                                      m1501(var79, 1981982287);
                                                      return Math.toRadians(var7);
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1666666813) {
                                                      break label530;
                                                   }

                                                   var79 ^= 973052124;
                                                   var7 += 90.0;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1398040610) {
                                                      int var95 = 1339899539 ^ var79;
                                                      return Math.toRadians(var7);
                                                   }
                                                   break label463;
                                                case 948202938:
                                                   break;
                                                case 2006849261:
                                                default:
                                                   break label463;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1165318887) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (347374465 ^ var79)) {
                                    int var104 = 1845940953 ^ var79;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 2130353106
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1672849466 ^ var79)) {
                                       var104 = 1843474818 ^ var79;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1398040610
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (996578753 ^ var79)) {
                                          var104 = 370511675 ^ var79;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 69090352
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (98138925 ^ var79)) {
                                             var104 = 863232223 ^ var79;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1699136312
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (843674764 ^ var79)) {
                                                var104 = 798024496 ^ var79;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -938657278
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (925123160 ^ var79)) {
                                                   var104 = 648834475 ^ var79;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 681554753
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1748129886 ^ var79)) {
                                                      var104 = 371898966 ^ var79;
                                                      throw new IllegalAccessException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1099295384) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1966315793 ^ var79)) {
                                 int var127 = 1184884820 ^ var79;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 563066338 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (98502281 ^ var79)) {
                                    var127 = 961740758 ^ var79;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1085900586
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (2081731278 ^ var79)) {
                                       var127 = 847350993 ^ var79;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1276040295
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1150358899 ^ var79)) {
                                          var127 = 1406589387 ^ var79;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1331150709
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (2120466352 ^ var79)) {
                                             var127 = 1263249615 ^ var79;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1205584669) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1433128868 ^ var79)) {
                              int var113 = 1370380938 ^ var79;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1003772254 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1052415903 ^ var79)) {
                                 var113 = 256395957 ^ var79;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1940230323 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1835228577 ^ var79)
                                    )
                                  {
                                    var113 = 117351675 ^ var79;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1882462288
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (933126324 ^ var79)) {
                                       var113 = 1984378727 ^ var79;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1655556854
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (767400559 ^ var79)) {
                                          var113 = 1393797710 ^ var79;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -430125391
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (360404444 ^ var79)) {
                                             var113 = 465540050 ^ var79;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1680673947
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1218657975 ^ var79)) {
                                                var113 = 956271396 ^ var79;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1666666813
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (844112827 ^ var79)) {
                                                   var113 = 1624788458 ^ var79;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -111955655
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1800608023 ^ var79)) {
                                                      var113 = 1750204448 ^ var79;
                                                      throw new IllegalAccessException();
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 808964578) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (894289708 ^ var79)) {
                           int var122 = 1799540618 ^ var79;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1903267501 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (887386754 ^ var79)) {
                              var122 = 365137650 ^ var79;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 953428513 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (781198390 ^ var79)) {
                                 var122 = 1877994992 ^ var79;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 233600651 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (760293701 ^ var79)) {
                                    var122 = 1741682122 ^ var79;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 2096387795
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (430336533 ^ var79)) {
                                       var122 = 1776887843 ^ var79;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1278878775) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (1727106253 ^ var79));

                  int var102 = 1300563580 ^ var79;
                  throw new RuntimeException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 382293969) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (1078725185 ^ var79));

               int var99 = 1045838418 ^ var79;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 350910251) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (988070903 ^ var79)) {
                  int var111 = 120552567 ^ var79;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -913342384 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (618209885 ^ var79)) {
                     var111 = 1784284515 ^ var79;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1633771870) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (811673026 ^ var79)) {
               int var96 = 646283105 ^ var79;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 339424569 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1837990442 ^ var79)) {
                  var96 = 1722753893 ^ var79;
                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1873920491) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1609867383);

         throw new RuntimeException("double");
      }
   }

   public static void applyFriction() {
      int var28;
      label231: {
         label218: {
            var28 = 1840678666;
            EntityPlayerSP var4 = mc.thePlayer;
            Potion var1 = Potion.moveSpeed;
            if (var4.isPotionActive(var1)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1840527443) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1840527443) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 415456122);

                  throw new IllegalAccessException("double");
               }

               var28 = 1825494267;
               double var7 = getSpeed();
               if (!(var7 < 0.367)) {
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1719052251) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1719052251) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1822077517);

                  throw new IllegalAccessException("double");
               }

               var28 = 812865967;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -2087006855) {
                  break label231;
               }

               label194:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                     case 232738224:
                        var28 = 524564547;
                        break label194;
                     case 515868259:
                        break;
                     case 1029474730:
                        break label194;
                     case 1486459399:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1795510694) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 832573457);

                        throw new RuntimeException("double");
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 211038789) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var25) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                     case -2048702901:
                        var28 ^= 122161372;
                        break;
                     case -98450920:
                        var28 ^= 1756387414;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1079836501) {
                  break label231;
               }

               var28 = 1063725507 ^ var28;
            } else {
               label207:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                     case 76662805:
                        var28 = 1749096488;
                     case 1587690646:
                        double var14 = getSpeed();
                        double var43;
                        if (((var43 = var14 - 0.255) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1)) >= (1749096488 ^ var28)) {
                           m1501(var28, 987647459);
                           return;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1107870019) {
                           var28 = 550654462 ^ var28;
                           break label207;
                        }
                     case 206162221:
                     default:
                        break label218;
                     case 2015131217:
                  }
               }
            }

            label187: {
               EntityPlayerSP var11 = mc.thePlayer;
               Potion var19 = Potion.moveSpeed;
               double var17;
               if (var11.isPotionActive(var19) != (1217612246 ^ var28)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1150963378) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -98450920) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (962160162 ^ var28)) {
                           int var31 = 1772547463 ^ var28;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1150963378 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (850219686 ^ var28)) {
                              var31 = 841442281 ^ var28;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  var28 = 1588762785 ^ var28;
                  var17 = 0.367;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1324446792) {
                     break label187;
                  }

                  var28 = m1501(var28, 1312318896);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 179410520) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var24) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                        case -1783150590:
                           var28 = m1501(var28, 174921963);
                           break;
                        case -1060264390:
                           var28 = 12731692 ^ var28;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -958427302) {
                     break label187;
                  }

                  var28 = m1501(var28, 1434903558);
               } else {
                  var28 = m1501(var28, 2108326021);
                  var17 = 0.255;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1446098279) {
                     break label187;
                  }

                  var28 = 946134206 ^ var28;
               }

               strafe(var17);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1793634152) {
                  int var33 = 1606565926 ^ var28;
                  return;
               }
               break label231;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1324446792) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1827577565 ^ var28)) {
                  int var34 = 1213078052 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -958427302 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (92316790 ^ var28)) {
                     var34 = 959210271 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1446098279 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (888526134 ^ var28)) {
                        var34 = 809649002 ^ var28;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -2048702901 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (490610478 ^ var28)) {
                           var34 = 473520963 ^ var28;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1107870019) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != (1703635162 ^ var28));

         int var10000 = 769990324 ^ var28;
         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1783150590) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1396712868 ^ var28)) {
            int var38 = 1159467647 ^ var28;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1060264390 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (377225489 ^ var28)) {
               var38 = 299964583 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1793634152 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (145498407 ^ var28)) {
                  var38 = 1694853769 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1079836501 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1084462182 ^ var28)) {
                     var38 = 1703853947 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -2087006855 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1480110611 ^ var28)) {
                        var38 = 1751459663 ^ var28;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f1703[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f1703[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f1703[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f1703[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f1703[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f1703[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f1703[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f1703[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f1703[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f1703[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f1703[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f1703[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f1703[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f1703[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f1703[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var3 = new Random(-4788490361611381196L).nextInt();
      f1701 = 278667391 ^ var3;
   }

   public static String ibxrmbacgj(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1500() {
      return new byte[]{
         105,
         4,
         35,
         50,
         8,
         99,
         43,
         20,
         96,
         33,
         44,
         56,
         71,
         21,
         25,
         67,
         104,
         82,
         106,
         54,
         83,
         28,
         37,
         105,
         86,
         37,
         78,
         118,
         25,
         12,
         57,
         74,
         120,
         110,
         88,
         106,
         121,
         114,
         95
      };
   }

   private static int m1501(int var0, int var1) {
      return var0 ^ var1;
   }
}
