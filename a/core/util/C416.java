package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.world.World;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C416 {
   private static final Minecraft f2583;
   private static int f2584;
   private transient int f2585;
   private static String f2586 = ByteBuffer.wrap(m2659()).asCharBuffer().toString();
   private static String[] f2587 = new String[13];

   public C416() {
      int var4 = 389389882;
      super();
      m2660(var4, 1314672584);
      var4 = 1500107250;
      this.f2585 = 1673743862 ^ f2584;
      m2660(var4, 551856301);
   }

   public static boolean isForwardPressed() {
      int var20 = 1665159454;
      boolean var4 = f2583.gameSettings.keyBindForward.isKeyDown();
      boolean var13 = f2583.gameSettings.keyBindBack.isKeyDown();
      if (var4 != var13) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 436373747) {
            return true;
         }
      } else {
         var20 = 804928325;
         boolean var9 = f2583.gameSettings.keyBindLeft.isKeyDown();
         boolean var17 = f2583.gameSettings.keyBindRight.isKeyDown();
         if (var9 == var17) {
            var20 = m2660(var20, 1356224287);
            byte var34 = (byte)(2133617754 ^ var20);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -110927149) {
               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 2145391114) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (24485494 ^ var20)) {
                     int var30 = 861070465 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -679068277 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1606525401 ^ var20)) {
                        var30 = 276332049 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -110927149 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1192352790 ^ var20)) {
                           var30 = 496092667 ^ var20;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1274654858 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1918597537 ^ var20)) {
                              var30 = 924836316 ^ var20;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }

            int var29 = 98348011 ^ var20;
            return (boolean)var34;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 2144459305) {
            var20 = 1317367281;
            byte var10 = 1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1949003658) {
               var20 = m2660(var20, 24735664);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 184028065) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var21) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                     case 1274654858:
                        var20 = 767569508 ^ var20;
                        break;
                     case 2145391114:
                        var20 = 725817908 ^ var20;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 637060011) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 637060011) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (48600893 ^ var20));

                     int var28 = 536118408 ^ var20;
                     throw new IOException("double");
                  }

                  m2660(var20, 508551108);
                  return (boolean)var10;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 436373747) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (844572978 ^ var20)) {
            int var10000 = 1554757334 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1949003658 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1132133644 ^ var20)) {
               var10000 = 1052815475 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 2144459305 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1642764860 ^ var20)) {
                  var10000 = 1993679811 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -691252774 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (193518641 ^ var20)) {
                     var10000 = 726409255 ^ var20;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   public static int getForwardValue() {
      int var1;
      int var15;
      label66: {
         var15 = 435078558;
         var1 = 0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -814338832) {
            var15 = 2047186930;
            if (!f2583.gameSettings.keyBindForward.isKeyDown()) {
               var15 = 1949823098;
               break label66;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -802373741) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -802373741) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 811914226);

               throw new IOException("double");
            }

            var15 = 659004199;
            var1 = 1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 977066297) {
               var15 = 1949823098;
               break label66;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 977066297) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1463486640 ^ var15)) {
               int var10000 = 2064299513 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -814338832 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (71830119 ^ var15)) {
                  var10000 = 301194943 ^ var15;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      if (f2583.gameSettings.keyBindBack.isKeyDown() != (1949823098 ^ var15)) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1581284397) {
            var15 ^= 946949003;
            var1 += -1279704050 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1647697802) {
               int var20 = 526793563 ^ var15;
               return var1;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1647697802) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (488169170 ^ var15)) {
               int var18 = 672868414 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1581284397 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (286398018 ^ var15)) {
                  var18 = 1724053605 ^ var15;
                  throw new IllegalAccessException();
               }
            }
         }
      } else {
         int var17 = 655847632 ^ var15;
         return var1;
      }
   }

   public static int getLeftValue() {
      int var13;
      var13 = 856906045;
      int var1 = 0;
      label62:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1734686231) {
         var13 = 1619810962;
         if (f2583.gameSettings.keyBindLeft.isKeyDown()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 73585811) {
               break label62;
            }

            var13 = 2023513878;
            var1 = 1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -991758157) {
               break label62;
            }

            var13 = 2102533639;
         } else {
            label69:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                  case 185569270:
                     var13 = 2102533639;
                  case 845825474:
                     break label69;
                  case 1048811186:
                  default:
                     break label62;
                  case 2084763127:
               }
            }
         }

         if (f2583.gameSettings.keyBindRight.isKeyDown() == (2102533639 ^ var13)) {
            m2660(var13, 733762725);
            return var1;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -359600069) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -359600069) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (2023277229 ^ var13));

            int var19 = 1813025831 ^ var13;
            throw new IOException("double");
         }

         var13 ^= 395035006;
         var1 += -1792663418 ^ var13;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1456405451) {
            int var18 = 1010275803 ^ var13;
            return var1;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 73585811) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (2065023267 ^ var13)) {
            int var10000 = 2065399993 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1456405451 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1875795300 ^ var13)) {
               var10000 = 938756178 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -991758157 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (18321907 ^ var13)) {
                  var10000 = 1701488524 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1217243886 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1565074809 ^ var13)) {
                     var10000 = 1694996392 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1734686231 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1002776668 ^ var13)) {
                        var10000 = 717061202 ^ var13;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   public static float getMoveYaw() {
      int var15;
      label106: {
         label95: {
            var15 = 424913520;
            float var6;
            if (C31.isActived()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -895659136) {
                  break label106;
               }

               var15 = 171739321;
               var6 = C31.getSmoothedYaw();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1373914568) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1373914568) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 2068233604);

                  throw new IOException("double");
               }

               label91:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                     case 64307930:
                        var15 = 465732738;
                     case 152728147:
                        break label91;
                     case 736382704:
                        break;
                     case 1804064345:
                     default:
                        break label95;
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 97057657) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var16) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                     case -569105392:
                        var15 = 853266155 ^ var15;
                        break;
                     case 1338539024:
                        var15 = 551568875 ^ var15;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1221219145) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -569105392) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (481525565 ^ var15)) {
                           int var10000 = 1024619174 ^ var15;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1221219145 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1690278178 ^ var15)) {
                              var10000 = 699787559 ^ var15;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  var15 = m2660(var15, 1571449321);
               }
            } else {
               var15 = 88110061;
               var6 = f2583.thePlayer.rotationYaw;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 704880488) {
                  break label95;
               }

               var15 = 1957897088;
            }

            float var9 = f2583.thePlayer.movementInput.moveForward;
            float var12 = f2583.thePlayer.movementInput.moveStrafe;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1516692477) {
               int var22 = 1399154701 ^ var15;
               return adjustYaw(var6, var9, var12);
            }
            break label106;
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 704880488) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (1898450141 ^ var15));

         int var23 = 1664320724 ^ var15;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1516692477) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1760089360 ^ var15)) {
            int var20 = 680057779 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -895659136 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1826559682 ^ var15)) {
               var20 = 1097466974 ^ var15;
               throw new IllegalAccessException();
            }
         }
      }
   }

   public static float adjustYaw(float var0, float var1, float var2) {
      int var46;
      label232: {
         label259: {
            label230: {
               label242: {
                  var46 = 897402652;
                  label218:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1410713375) {
                     var46 = 1075775029;
                     C342 var8 = C359.INSTANCE.getModuleCollection();
                     C245 var6 = var8.getModule(C245.class);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 16265642) {
                        break label242;
                     }

                     var46 = 1731321447;
                     if (var6 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 965669691) {
                           break label232;
                        }

                        var46 = 199539660;
                        if (var6.isEnabled()) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1596317280) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -784321560) {
                                 }
                              } while (
                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 453807083
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1596317280
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1592388319
                              );

                              throw new IOException("double");
                           }

                           var46 = 1511447859;
                           if (!Float.isNaN(var6.getTargetYaw())) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -793319014) {
                                 return var6.getTargetYaw();
                              }
                              break label218;
                           }

                           var46 = 1721044077;
                        } else {
                           var46 = 1721044077;
                        }
                     } else {
                        label225:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                              case 133233110:
                                 var46 = 1721044077;
                                 break label225;
                              case 194687344:
                              default:
                                 break label218;
                              case 411629246:
                                 break;
                              case 442255290:
                                 break label225;
                           }
                        }
                     }

                     float var69;
                     if (((var69 = var1 - 0.0F) == 0.0F ? 0 : (var69 < 0.0F ? -1 : 1)) < (1721044077 ^ var46)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 883450731) {
                           break label218;
                        }

                        var46 = 826284688 ^ var46;
                        var0 += 180.0F;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1096239126) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1096239126) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1840426460 ^ var46));

                           int var10000 = 1951395628 ^ var46;
                           throw new IOException("double");
                        }

                        var46 = 1296500092 ^ var46;
                     } else {
                        var46 ^= 2080841708;
                     }

                     float var70;
                     if (((var70 = var2 - 0.0F) == 0.0F ? 0 : (var70 < 0.0F ? -1 : 1)) == (445780865 ^ var46)) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                              case 58400603:
                                 int var66 = 26244259 ^ var46;
                                 return MathHelper.wrapAngleTo180_float(var0);
                              case 1015119856:
                                 break;
                              case 1841883469:
                              default:
                                 break label230;
                              case 1927810932:
                                 return MathHelper.wrapAngleTo180_float(var0);
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -728720376) {
                        var46 = 2069959334 ^ var46;
                        float var30;
                        float var71;
                        if (((var71 = var1 - 0.0F) == 0.0F ? 0 : (var71 < 0.0F ? -1 : 1)) == (1643315495 ^ var46)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 261622075) {
                              break label242;
                           }

                           var46 = 1314487309 ^ var46;
                           var30 = 1.0F;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 2102651217) {
                              break label259;
                           }

                           var46 = 2142409733 ^ var46;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 187700179) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var47) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                 case -2134423174:
                                    var46 = m2660(var46, 454846200);
                                    break;
                                 case -784321560:
                                    var46 = 1361873322 ^ var46;
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1478786746) {
                              break label230;
                           }

                           label183:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                 case 22584756:
                                    var46 ^= 1510251768;
                                    break label183;
                                 case 698593123:
                                 default:
                                    break label232;
                                 case 1701635617:
                                    break;
                                 case 2109978655:
                                    break label183;
                              }
                           }
                        } else {
                           var46 = 1716976094 ^ var46;
                           float var38 = Math.signum(var1);
                           var30 = 0.5F * var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1026541512) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1026541512) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1870731940 ^ var46));

                              int var64 = 1329283407 ^ var46;
                              throw new RuntimeException("double");
                           }

                           var46 = 379972566 ^ var46;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -2013226632) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -2013226632) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1544300192 ^ var46));

                           int var63 = 497845646 ^ var46;
                           throw new IOException("double");
                        }

                        var46 = 1487237410 ^ var46;
                        float var40 = -90.0F * var30;
                        float var43 = Math.signum(var2);
                        float var41 = var40 * var43;
                        var0 += var41;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1294667882) {
                           int var62 = 1386677551 ^ var46;
                           return MathHelper.wrapAngleTo180_float(var0);
                        }
                        break label259;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -793319014) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (2114522872 ^ var46)) {
                        int var54 = 216153797 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -728720376 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1561408205 ^ var46)) {
                           var54 = 2103735950 ^ var46;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1410713375 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1429882193 ^ var46)) {
                              var54 = 67536125 ^ var46;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 883450731 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (69054525 ^ var46)) {
                                 var54 = 1975115817 ^ var46;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 261622075) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (935080968 ^ var46)) {
                     int var67 = 887307218 ^ var46;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 16265642 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (107503709 ^ var46)) {
                        var67 = 1507302235 ^ var46;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1478786746) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (177374754 ^ var46));

            int var65 = 1248895028 ^ var46;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -669828848) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1410335115 ^ var46)) {
               int var59 = 40160964 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1294667882 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (682182466 ^ var46)) {
                  var59 = 1133930173 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 2102651217 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1716517545 ^ var46)) {
                     var59 = 2092284976 ^ var46;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 965669691) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (277978028 ^ var46));

      int var58 = 383223568 ^ var46;
      throw new IOException("double");
   }

   public static float getDirectionYaw() {
      int var26 = 925984318;
      double var0 = getSpeed();
      if (var0 == 0.0) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1182060047) {
            return MathHelper.wrapAngleTo180_float(f2583.thePlayer.rotationYaw);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1182060047) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1597493582);

            throw new IllegalAccessException("double");
         }
      } else {
         var26 = m2660(var26, 49472090);
         double var8 = f2583.thePlayer.motionZ;
         double var23 = f2583.thePlayer.motionX;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1373887711) {
            var26 ^= 32152752;
            float var14 = (float)Math.toDegrees(Math.atan2(var8, var23));
            float var15 = var14 - 90.0F;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1589066079) {
               int var30 = 606114249 ^ var26;
               return MathHelper.wrapAngleTo180_float(var15);
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -2142484248) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1007236923 ^ var26)) {
               int var10000 = 900609948 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1589066079 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (716727825 ^ var26)) {
                  var10000 = 1598977802 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1373887711 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (754272355 ^ var26)) {
                     var10000 = 647238925 ^ var26;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   public static double getBaseMoveSpeed() {
      int var23 = 278855986;
      double var7 = 0.28015;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -2064119408) {
         var23 = 710506053;
         if (getSpeedTime() > 0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1389081129) {
               var23 = 675553815;
               double var20 = getSpeedLevel();
               double var18 = 0.15 * var20;
               double var16 = 1.0 + var18;
               var7 = 0.28015 * var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1109463225) {
                  return var7;
               }
            }
         } else {
            label44:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                  case 34439036:
                  case 1305740206:
                     return var7;
                  case 1092593084:
                     break;
                  case 2058429921:
                  default:
                     break label44;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -2064119408) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (48329345 ^ var23)) {
            int var10000 = 1045837611 ^ var23;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1389081129 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1926850571 ^ var23)) {
               var10000 = 1187454396 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1017149901 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (993293820 ^ var23)) {
                  var10000 = 427191642 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1109463225 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (950855602 ^ var23)) {
                     var10000 = 2091830185 ^ var23;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public static double getBaseJumpHigh(int var0) {
      int var21;
      label142: {
         label141: {
            var21 = 1962713190;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1478163661) {
               var21 = 423097984;
               double var6 = 0.452;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -910183424) {
                  break label141;
               }

               var21 = 1389810696;
               byte var3 = 1;
               if (var0 == var3) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1766416318) {
                     var21 = 732359931;
                     var6 = 0.49720000000000003;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1563912153) {
                        var21 = 1292476444;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21) != 88271679) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var22) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var21)) {
                              case 1749876962:
                                 var21 = m2660(var21, 786005714);
                                 break;
                              case 1958164232:
                                 var21 = m2660(var21, 1833318447);
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 512161395) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 512161395) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != (1776217456 ^ var21));

                              int var33 = 1877373270 ^ var21;
                              throw new IllegalAccessException("double");
                           }

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                                 case 23383167:
                                    int var32 = 1222219093 ^ var21;
                                    return var6;
                                 case 788296071:
                                    break;
                                 case 1221784279:
                                 default:
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1749876962) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != (424574609 ^ var21));

                                    int var31 = 593151252 ^ var21;
                                    throw new IllegalAccessException("double");
                                 case 1849013696:
                                    return var6;
                              }
                           }
                        }
                     }
                     break label142;
                  }
                  break label141;
               }

               label137:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                     case 8415257:
                        var21 = 1986203066;
                     case 808519568:
                        break label137;
                     case 850058029:
                     default:
                        break label142;
                     case 1713860165:
                  }
               }

               byte var18 = (byte)(1986203064 ^ var21);
               if (var0 < var18) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                        case 66526594:
                           break;
                        case 90152187:
                           int var27 = 1567245857 ^ var21;
                           return var6;
                        case 562346435:
                           return var6;
                        case 1329428008:
                        default:
                           break label141;
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1290244653) {
                  var21 ^= 1751290129;
                  var6 = 0.5424;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -267590312) {
                     int var26 = 889771824 ^ var21;
                     return var6;
                  }
                  break label142;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1478163661) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1883583049 ^ var21)) {
                  int var10000 = 569952168 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1290244653 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1503762309 ^ var21)) {
                     var10000 = 1877318943 ^ var21;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1958164232) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (460591018 ^ var21)) {
               int var34 = 1591175801 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1766416318 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1439253952 ^ var21)) {
                  var34 = 1277466976 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -910183424 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1629053409 ^ var21)) {
                     var34 = 2086809216 ^ var21;
                     throw new IOException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -267590312) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (585800736 ^ var21)) {
            int var28 = 1628531325 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1563912153 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (938156373 ^ var21)) {
               var28 = 2063899523 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1481268441 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1855590607 ^ var21)) {
                  var28 = 765713456 ^ var21;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public static double getJumpMotion() {
      int var5 = 1534312709;
      if (getSpeedTime() <= 0) {
         var5 = 1234657982;
         byte var11 = 0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1287329266) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1287329266) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 262221198);

            throw new IllegalAccessException("double");
         } else {
            return getBaseJumpHigh(var11);
         }
      } else {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -610400214) {
            var5 = 26244605;
            int var1 = getSpeedLevel();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 209956840) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 209956840) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1185433335);

               throw new RuntimeException("double");
            }

            label88:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var5)) {
                  case 24604429:
                     var5 = 1526406910;
                  case 476260080:
                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var5) != 4642551) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var6) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var5)) {
                           case -1960341536:
                              var5 = m2660(var5, 159580691);
                              break;
                           case -673646606:
                              var5 = m2660(var5, 1109191953);
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -952131720) {
                        m2660(var5, 2045010541);
                        return getBaseJumpHigh(var1);
                     }
                     break label88;
                  case 841177417:
                     break;
                  case 982115235:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 136088595) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1210319706);

                     throw new IllegalAccessException("double");
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1960341536) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1227570103 ^ var5)) {
               int var10000 = 1200375646 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -952131720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (986324569 ^ var5)) {
                  var10000 = 1568901773 ^ var5;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -610400214 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (70172532 ^ var5)) {
                     var10000 = 417107179 ^ var5;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public static double getSpeed() {
      double var3 = f2583.thePlayer.motionX;
      double var8 = f2583.thePlayer.motionZ;
      return getSpeed(var3, var8);
   }

   public static double getSpeed(double var0, double var2) {
      int var11 = 1497873331;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -901915238) {
         return Math.hypot(var0, var2);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -901915238) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1580575568
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -736698525
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1171256165
         );

         throw new IllegalAccessException();
      }
   }

   public static void setSpeed(double var0) {
      int var7 = 130280952;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1042247616) {
         var7 = 1042877596;
         float var4 = getDirectionYaw();
         setSpeed(var0, var4);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -246913823) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -246913823) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (81671187 ^ var7)) {
            int var10000 = 383968301 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -92269055 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1320106072 ^ var7)) {
               var10000 = 1225799924 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1042247616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (537953404 ^ var7)) {
                  var10000 = 1207007868 ^ var7;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public static void setSpeed(double var0, float var2) {
      int var32 = 859195117;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1716373655) {
         var32 = 980576785;
         EntityPlayerSP var7 = f2583.thePlayer;
         double var16 = -Math.sin(Math.toRadians(var2));
         double var18 = var16 * var0;
         var7.motionX = var18;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -745320311) {
            var32 = 973086246;
            EntityPlayerSP var9 = f2583.thePlayer;
            double var25 = Math.cos(Math.toRadians(var2));
            double var27 = var25 * var0;
            var9.motionZ = var27;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -805244623) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -805244623) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1720105542);

               throw new RuntimeException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1687639435) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1105738163
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -745320311
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 631640582
            );

            throw new RuntimeException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1716373655) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1848837832);

         throw new IOException("double");
      }
   }

   public static void addSpeed(double var0, float var2) {
      int var40 = 1790482890;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1438961235) {
         var40 = 516859050;
         EntityPlayerSP var7 = f2583.thePlayer;
         double var10 = var7.motionX;
         double var24 = -Math.sin(Math.toRadians(var2));
         double var26 = var24 * var0;
         double var12 = var10 + var26;
         var7.motionX = var12;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -160094896) {
            var40 = 329839728;
            EntityPlayerSP var9 = f2583.thePlayer;
            double var14 = var9.motionZ;
            double var33 = Math.cos(Math.toRadians(var2));
            double var35 = var33 * var0;
            double var16 = var14 + var35;
            var9.motionZ = var16;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -1656249472) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1438961235) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1396855636 ^ var40)) {
            int var10000 = 1209888476 ^ var40;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -1656249472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (964659214 ^ var40)) {
               var10000 = 1767656516 ^ var40;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -705972190 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1635236519 ^ var40)) {
                  var10000 = 258364835 ^ var40;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -160094896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (2124066722 ^ var40)) {
                     var10000 = 1005695421 ^ var40;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   public static int getSpeedLevel() {
      int var14 = 1013201157;
      EntityPlayerSP var2 = f2583.thePlayer;
      Potion var1 = Potion.moveSpeed;
      if (var2.isPotionActive(var1)) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -484325335) {
            EntityPlayerSP var6 = f2583.thePlayer;
            Potion var10 = Potion.moveSpeed;
            int var8 = var6.getActivePotionEffect(var10).getAmplifier();
            byte var11 = 1;
            return var8 + var11;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -484325335) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 277004391);

            throw new IOException("double");
         }
      } else {
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
               case 48868477:
                  break;
               case 84021789:
                  var14 = 1462455499;
               case 1152191013:
                  return (byte)(1462455499 ^ var14);
               case 230055084:
               default:
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1545446791) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 329925154
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1185257894
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1178614810
                  );

                  throw new IllegalAccessException();
            }
         }
      }
   }

   public static int getSpeedTime() {
      int var12 = 829986582;
      EntityPlayerSP var2 = f2583.thePlayer;
      Potion var1 = Potion.moveSpeed;
      if (!var2.isPotionActive(var1)) {
         return 0;
      } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1950041935) {
         EntityPlayerSP var6 = f2583.thePlayer;
         Potion var9 = Potion.moveSpeed;
         return var6.getActivePotionEffect(var9).getDuration();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1950041935) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1758516921
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1499687417
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 807469404
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -245174053
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1189578003
         );

         throw new IllegalAccessException();
      }
   }

   public static float getAllowedHorizontalDistance() {
      int var41 = 34308991;
      World var7 = f2583.thePlayer.worldObj;
      BlockPos var1 = new BlockPos;
      double var23 = f2583.thePlayer.posX;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 274471928) {
         var41 = 1928827838;
         int var25 = MathHelper.floor_double(var23);
         EntityPlayerSP var28 = f2583.thePlayer;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1749246477) {
            var41 = 32723269;
            int var32 = MathHelper.floor_double(var28.getEntityBoundingBox().minY);
            byte var4 = 1;
            int var33 = var32 - var4;
            double var36 = f2583.thePlayer.posZ;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 261786152) {
               var41 = 545980665;
               int var38 = MathHelper.floor_double(var36);
               var1.<init>(var25, var33, var38);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 72878025) {
                  var41 = 303966804;
                  IBlockState var8 = var7.getBlockState(var1);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1863232864) {
                     var41 = 1329138709;
                     float var10 = var8.getBlock().slipperiness;
                     float var5 = var10 * 0.91F;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 2043175082) {
                        float var14 = f2583.thePlayer.getAIMoveSpeed();
                        float var20 = var5 * var5;
                        float var21 = var20 * var5;
                        float var18 = 0.16277136F / var21;
                        return var14 * var18;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 2043175082) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 581061035);

                     throw new IllegalAccessException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1863232864) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1838811106);

                  throw new IllegalAccessException("double");
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 72878025) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1197530157 ^ var41)) {
                  int var10000 = 1696354155 ^ var41;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 261786152 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (371732878 ^ var41)) {
                     var10000 = 8784868 ^ var41;
                     throw new IOException();
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1710769733) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 103753746
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1749246477
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1499590159
            );

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 274471928) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1218292159);

         throw new IOException("double");
      }
   }

   public static double[] predictMovement() {
      int var92;
      label148: {
         label159: {
            label146: {
               label145: {
                  label144: {
                     var92 = 1992099860;
                     float var11 = getLeftValue();
                     float var6 = var11 * 0.98F;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -1243070301) {
                        var92 = 820074974;
                        float var14 = getForwardValue();
                        float var7 = var14 * 0.98F;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -2029334799) {
                           break label144;
                        }

                        var92 = 1136488932;
                        float var17 = var6 * var6;
                        float var51 = var7 * var7;
                        float var8 = var17 + var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 501976866) {
                           break label144;
                        }

                        var92 = 1909887770;
                        if (!(var8 >= 1.0E-4F)) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var92)) {
                                 case 210750676:
                                    var92 = 998995977;
                                    break label148;
                                 case 486248697:
                                    break;
                                 case 974750501:
                                    break label148;
                                 case 1565145037:
                                 default:
                                    break label145;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -1900767021) {
                           break label146;
                        }

                        var92 = 1289410648;
                        float var86 = MathHelper.sqrt_float(var8);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1725350594) {
                           var92 = 123066116;
                           if (var86 < 1.0F) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 984528928) {
                                 break label159;
                              }

                              var92 = 714772681;
                              var86 = 1.0F;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1423214153) {
                                 break label159;
                              }

                              var92 = 101614277;
                           } else {
                              label135:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var92)) {
                                    case 115375814:
                                       var92 = 101614277;
                                       break label135;
                                    case 564748228:
                                    default:
                                       break label146;
                                    case 1237762687:
                                       break label135;
                                    case 1714302880:
                                 }
                              }
                           }

                           float var26 = getAllowedHorizontalDistance();
                           float var87 = var26 / var86;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 812914216) {
                              break label159;
                           }

                           var92 = 573274349 ^ var92;
                           float var30 = f2583.thePlayer.rotationYaw;
                           float var31 = var30 * (float) Math.PI;
                           float var9 = MathHelper.sin(var31 / 180.0F);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 556781889) {
                              break label144;
                           }

                           var92 = 695496847 ^ var92;
                           float var36 = f2583.thePlayer.rotationYaw;
                           float var37 = var36 * (float) Math.PI;
                           float var10 = MathHelper.cos(var37 / 180.0F);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1787581752) {
                              break label145;
                           }

                           var92 ^= 988495248;
                           float var84 = var6 * var87;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -1110066759) {
                              break label145;
                           }

                           var92 = 401517727 ^ var92;
                           float var85 = var7 * var87;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 44096833) {
                              var92 = 217731958 ^ var92;
                              double[] var45 = new double[(byte)(749619420 ^ var92)];
                              byte var61 = (byte)(749619422 ^ var92);
                              float var65 = var84 * var10;
                              float var79 = var85 * var9;
                              double var67 = var65 - var79;
                              var45[var61] = var67;
                              byte var62 = (byte)(749619423 ^ var92);
                              float var70 = var85 * var10;
                              float var82 = var84 * var9;
                              double var72 = var70 + var82;
                              var45[var62] = var72;
                              return var45;
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -1243070301) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1217831443 ^ var92)) {
                           int var10000 = 52383973 ^ var92;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 44096833 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (391674522 ^ var92)) {
                              var10000 = 1022915168 ^ var92;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1725350594 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (779485874 ^ var92)) {
                                 var10000 = 76893153 ^ var92;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 556781889) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1362519265 ^ var92)) {
                        int var103 = 1710064227 ^ var92;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 501976866 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (261148082 ^ var92)) {
                           var103 = 1002608175 ^ var92;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -2029334799 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (2044924525 ^ var92)) {
                              var103 = 791591056 ^ var92;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1787581752) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1460575384 ^ var92)) {
                     int var101 = 1640926674 ^ var92;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -1110066759 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1193298020 ^ var92)) {
                        var101 = 1543180136 ^ var92;
                        throw new IOException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -1900767021) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != (236088799 ^ var92));

            int var100 = 225587463 ^ var92;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1701988081) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1060150798 ^ var92)) {
               int var96 = 582931848 ^ var92;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1423214153 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (535539470 ^ var92)) {
                  var96 = 1155025809 ^ var92;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 984528928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (836759934 ^ var92)) {
                     var96 = 852017677 ^ var92;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 812914216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (638990702 ^ var92)) {
                        var96 = 1808819639 ^ var92;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }

      double[] var47 = new double[(byte)(998995979 ^ var92)];
      byte var63 = (byte)(998995977 ^ var92);
      var47[var63] = 0.0;
      byte var64 = (byte)(998995976 ^ var92);
      var47[var64] = 0.0;
      return var47;
   }

   public static void fixStrafe(float var0) {
      int var118;
      label459: {
         label458: {
            label492: {
               label455: {
                  label490: {
                     label453: {
                        label452: {
                           label472: {
                              var118 = 1083108865;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 74936330) {
                                 var118 = 1254625721;
                                 float var6 = f2583.thePlayer.rotationYaw;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1447071178) {
                                    break label472;
                                 }

                                 var118 = 1985869788;
                                 float var74 = getForwardValue();
                                 float var100 = getLeftValue();
                                 float var7 = adjustYaw(var6, var74, var100);
                                 float var8 = var7 - var0;
                                 float var9 = var8 + 22.5F;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -1292910877) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1758267803) {
                                       }
                                    } while (
                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 842156612
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -1292910877
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 669379437
                                    );

                                    throw new IOException("double");
                                 }

                                 var118 = 623706652;
                                 float var4 = MathHelper.wrapAngleTo180_float(var9);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 694685921) {
                                    break label472;
                                 }

                                 var118 = 1173410162;
                                 int var13 = (int)(var4 + 180.0F);
                                 byte var78 = 45;
                                 int var14 = var13 / var78;
                                 byte var79 = 8;
                                 int var15 = var14 % var79;
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15 ^ var118)) {
                                    case 126013472:
                                       label439:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var118)) {
                                             case 126013500:
                                                var118 = 1176982943;
                                                break label439;
                                             case 1378997303:
                                             default:
                                                break label453;
                                             case 1952171112:
                                                break label439;
                                             case 2097454814:
                                          }
                                       }

                                       MovementInput var18 = f2583.thePlayer.movementInput;
                                       var18.moveForward = 0.0F;
                                       MovementInput var21 = f2583.thePlayer.movementInput;
                                       var21.moveStrafe = -1.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 825928954) {
                                          break label490;
                                       }

                                       var118 = m2660(var118, 2019057699);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var118) != 152454755) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var110) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var118)) {
                                             case -201740831:
                                                var118 = 832307883 ^ var118;
                                                break;
                                             case 1357657418:
                                                var118 = m2660(var118, 1174319550);
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 2132392120) {
                                          break label458;
                                       }

                                       var118 = m2660(var118, 1934285225);
                                       break;
                                    case 126013474:
                                       label446:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var118)) {
                                             case 126013500:
                                                var118 = 49615369;
                                             case 235564990:
                                                break label446;
                                             case 1981533333:
                                             default:
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 797346706) {
                                                   }
                                                } while (
                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1961339486
                                                      || mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1947045120
                                                      || mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 905467374
                                                      || mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1357657418
                                                      || mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 902098229
                                                      || mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1274218355
                                                      || mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 199079747
                                                );

                                                throw new RuntimeException("double");
                                             case 2013997395:
                                          }
                                       }

                                       MovementInput var58 = f2583.thePlayer.movementInput;
                                       var58.moveForward = -1.0F;
                                       MovementInput var61 = f2583.thePlayer.movementInput;
                                       var61.moveStrafe = -1.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 396922952) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 396922952) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != (1722422104 ^ var118));

                                          int var134 = 1325226522 ^ var118;
                                          throw new IOException("double");
                                       }

                                       var118 = 2120023223 ^ var118;
                                       break;
                                    case 126013476:
                                       var118 = m2660(var118, 1913525764);
                                       MovementInput var34 = f2583.thePlayer.movementInput;
                                       var34.moveForward = 1.0F;
                                       MovementInput var37 = f2583.thePlayer.movementInput;
                                       var37.moveStrafe = 0.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -1074381903) {
                                          break label455;
                                       }

                                       var118 = 2146289736 ^ var118;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var118) != 195339675) {
                                             throw null;
                                          }

                                          throw new IllegalAccessException();
                                       } catch (IllegalAccessException var106) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var118)) {
                                             case 1083734514:
                                                var118 = 797865474 ^ var118;
                                                break;
                                             case 1341261817:
                                                var118 = 1315125699 ^ var118;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1022085603) {
                                          break label490;
                                       }

                                       var118 = m2660(var118, 456431490);
                                       break;
                                    case 126013478:
                                       var118 = m2660(var118, 666738580);
                                       MovementInput var64 = f2583.thePlayer.movementInput;
                                       var64.moveForward = 1.0F;
                                       MovementInput var67 = f2583.thePlayer.movementInput;
                                       var67.moveStrafe = -1.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 308967219) {
                                          break label472;
                                       }

                                       var118 = m2660(var118, 1850150194);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var118) != 122941280) {
                                             throw null;
                                          }

                                          throw new IllegalAccessException();
                                       } catch (IllegalAccessException var107) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var118)) {
                                             case -358872302:
                                                var118 = 828659247 ^ var118;
                                                break;
                                             case 1615994528:
                                                var118 = m2660(var118, 1614648473);
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1639889515) {
                                          break label459;
                                       }

                                       var118 = 278804979 ^ var118;
                                       break;
                                    case 126013497:
                                       label432:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var118)) {
                                             case 126013500:
                                                var118 = 1068365132;
                                                break label432;
                                             case 834022119:
                                             default:
                                                break label490;
                                             case 1477312189:
                                                break;
                                             case 1600191613:
                                                break label432;
                                          }
                                       }

                                       MovementInput var40 = f2583.thePlayer.movementInput;
                                       var40.moveForward = 0.0F;
                                       MovementInput var43 = f2583.thePlayer.movementInput;
                                       var43.moveStrafe = 1.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -43013535) {
                                          break label490;
                                       }

                                       var118 = 86520154 ^ var118;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var118) != 23269743) {
                                             throw null;
                                          }

                                          throw new IOException();
                                       } catch (IOException var109) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var118)) {
                                             case -2088050463:
                                                var118 = 1778997150 ^ var118;
                                                break;
                                             case -735174479:
                                                var118 = m2660(var118, 1627246484);
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -742368238) {
                                          break label452;
                                       }

                                       var118 ^= 651289916;
                                       break;
                                    case 126013498:
                                       var118 = m2660(var118, 2038252013);
                                       MovementInput var46 = f2583.thePlayer.movementInput;
                                       var46.moveForward = 1.0F;
                                       MovementInput var49 = f2583.thePlayer.movementInput;
                                       var49.moveStrafe = 1.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -462650119) {
                                          break label492;
                                       }

                                       var118 = 579996728 ^ var118;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var118) != 173875612) {
                                             throw null;
                                          }

                                          throw new IOException();
                                       } catch (IOException var111) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var118)) {
                                             case -251861704:
                                                var118 = 71461706 ^ var118;
                                                break;
                                             case 1254813690:
                                                var118 = m2660(var118, 1392814610);
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -756039832) {
                                          break label492;
                                       }

                                       var118 = 1727273299 ^ var118;
                                       break;
                                    case 126013500:
                                       var118 = 1540046493;
                                       MovementInput var52 = f2583.thePlayer.movementInput;
                                       var52.moveForward = -1.0F;
                                       MovementInput var55 = f2583.thePlayer.movementInput;
                                       var55.moveStrafe = 0.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -564529942) {
                                          break label458;
                                       }

                                       var118 = m2660(var118, 850746995);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var118) != 207925939) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var112) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var118)) {
                                             case 1274218355:
                                                var118 = m2660(var118, 1382723138);
                                                break;
                                             case 1947045120:
                                                var118 = 898989836 ^ var118;
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -660179615) {
                                          break label455;
                                       }

                                       var118 = 1203576850 ^ var118;
                                       break;
                                    case 126013502:
                                       var118 = 690984858;
                                       MovementInput var70 = f2583.thePlayer.movementInput;
                                       var70.moveForward = -1.0F;
                                       MovementInput var73 = f2583.thePlayer.movementInput;
                                       var73.moveStrafe = 1.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1232911569) {
                                          break label453;
                                       }

                                       var118 = 1830396211;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var118) != 56739147) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var108) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var118)) {
                                             case 1263407330:
                                                var118 = m2660(var118, 578350397);
                                                break;
                                             case 1758267803:
                                                var118 = 1796288289;
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1485404427) {
                                          break label459;
                                       }

                                       var118 = 397984159 ^ var118;
                                       break;
                                    default:
                                       var118 = 2091511486;
                                 }

                                 if (f2583.thePlayer.movementInput.sneak == (2091511486 ^ var118)) {
                                    int var142 = 700321736 ^ var118;
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -447777293) {
                                    break label452;
                                 }

                                 var118 = 1686185069 ^ var118;
                                 MovementInput var28 = f2583.thePlayer.movementInput;
                                 float var82 = var28.moveForward;
                                 float var83 = var82 * 0.3F;
                                 var28.moveForward = var83;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == -1052354920) {
                                    var118 = 1261150784 ^ var118;
                                    MovementInput var31 = f2583.thePlayer.movementInput;
                                    float var84 = var31.moveStrafe;
                                    float var85 = var84 * 0.3F;
                                    var31.moveStrafe = var85;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == -1743043430) {
                                       int var138 = 102009317 ^ var118;
                                       return;
                                    }
                                    break label452;
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -1052354920) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (982940197 ^ var118)) {
                                    int var136 = 1510604525 ^ var118;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 74936330
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (765617681 ^ var118)) {
                                       var136 = 1640374917 ^ var118;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -735174479) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (426896828 ^ var118)) {
                                 int var150 = 1673084720 ^ var118;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 308967219
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (355062220 ^ var118)) {
                                    var150 = 616916401 ^ var118;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 694685921
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (888735089 ^ var118)) {
                                       var150 = 1647707851 ^ var118;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 1447071178
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (1169305698 ^ var118)) {
                                          var150 = 388436442 ^ var118;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 1083734514
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (531300097 ^ var118)) {
                                             var150 = 1382420927 ^ var118;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 1263407330
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (1820072534 ^ var118)) {
                                                var150 = 939131529 ^ var118;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == -2088050463
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (241554381 ^ var118)) {
                                                   var150 = 1527435383 ^ var118;
                                                   throw new IOException();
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
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -742368238) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (244992472 ^ var118)) {
                              int var139 = 1286453603 ^ var118;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == -447777293 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (2132522526 ^ var118)
                                 )
                               {
                                 var139 = 623654250 ^ var118;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == -1743043430
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (669708173 ^ var118)) {
                                    var139 = 1071713000 ^ var118;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != 1232911569) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != (467378878 ^ var118));

                     int var135 = 1406888975 ^ var118;
                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -43013535) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (812514450 ^ var118)) {
                        int var147 = 677754404 ^ var118;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 825928954 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (1611319375 ^ var118)) {
                           var147 = 983364340 ^ var118;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 1022085603 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (1163727349 ^ var118)) {
                              var147 = 1074849814 ^ var118;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -660179615) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (1734098974 ^ var118)) {
                     int var132 = 1076421680 ^ var118;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == -1074381903 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (665803737 ^ var118)) {
                        var132 = 1809045196 ^ var118;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -756039832) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (1885607280 ^ var118)) {
                  int var10000 = 1375545693 ^ var118;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == -462650119 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (922127637 ^ var118)) {
                     var10000 = 90327862 ^ var118;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -251861704) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (451327459 ^ var118)) {
               int var143 = 184706749 ^ var118;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 1254813690 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (1722746911 ^ var118)) {
                  var143 = 1974940492 ^ var118;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == -564529942 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (1163672376 ^ var118)) {
                     var143 = 2018673318 ^ var118;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 2132392120 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (1099443336 ^ var118)) {
                        var143 = 342051628 ^ var118;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) != -201740831) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (235800723 ^ var118)) {
            int var129 = 764218196 ^ var118;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 1639889515 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (1224313847 ^ var118)) {
               var129 = 62034317 ^ var118;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == 1485404427 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var118) == (867699663 ^ var118)) {
                  var129 = 1280332403 ^ var118;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   static {
      f2587[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2587[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f2587[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f2587[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f2587[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f2587[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f2587[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f2587[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f2587[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2587[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f2587[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f2587[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f2587[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var6 = 1706635898;
      int var3 = new Random(2934881235149222671L).nextInt();
      f2584 = -1072544460 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 768185299) {
         f2583 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 768185299) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 814658771
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -840910270
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1444648833
         );

         throw new IOException();
      }
   }

   public static String jjuwrsifnb(byte[] var0, int var1) {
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
      String var29 = f2586;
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

   private static byte[] m2659() {
      return new byte[0];
   }

   private static int m2660(int var0, int var1) {
      return var1 ^ var0;
   }
}
