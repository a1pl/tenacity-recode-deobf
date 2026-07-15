package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C358 {
   private static final Minecraft f2183;
   private static int f2184;
   private transient int f2185;
   private static String[] f2186 = new String[19];

   public C358() {
      int var4 = 628749804;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 55460645:
            case 144468224:
               var4 = 1983134588;
               this.f2185 = 408952798 ^ f2184;
               m2196(var4, 1801159154);
               return;
            case 2015072029:
            default:
               throw new IllegalAccessException();
            case 2059913549:
         }
      }
   }

   public static boolean isJumping() {
      int var10;
      label125: {
         var10 = 418069605;
         if (f2183.currentScreen == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -950410456) {
               break label125;
            }

            var10 = 1747221173;
            if (C218.isKeyDown(f2183.gameSettings.keyBindJump.getKeyCode())) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1092867499) {
                  var10 = 1910276188;
                  byte var7 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1897659677) {
                     var10 = m2196(var10, 1596203530);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 184652926) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var11) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                           case 1439599297:
                              var10 = m2196(var10, 662427723);
                              break;
                           case 2009404081:
                              var10 = 591047493 ^ var10;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1846560920) {
                        label96:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                              case 178781270:
                                 int var16 = 1584762395 ^ var10;
                                 return (boolean)var7;
                              case 1353905964:
                                 return (boolean)var7;
                              case 1491352988:
                                 break;
                              case 2140419222:
                              default:
                                 break label96;
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1846560920) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (944353067 ^ var10)) {
                           int var10000 = 1340511492 ^ var10;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 2009404081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (483034866 ^ var10)) {
                              var10000 = 1836329704 ^ var10;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }
               break label125;
            }

            var10 = m2196(var10, 1436154306);
         } else {
            var10 = 1035830135;
         }

         byte var24 = (byte)(1035830135 ^ var10);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -303293511) {
            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1648609214) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1536495552 ^ var10)) {
                  int var22 = 1252827919 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -303293511 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1648354565 ^ var10)) {
                     var22 = 1420943618 ^ var10;
                     throw new IOException("double");
                  }
               }
            }
         }

         int var21 = 1846150271 ^ var10;
         return (boolean)var24;
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1897659677) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (176422037 ^ var10)) {
            int var17 = 2132004608 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1439599297 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1397970511 ^ var10)) {
               var17 = 1558783143 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1092867499 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1122941543 ^ var10)) {
                  var17 = 1316913649 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -950410456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1737915235 ^ var10)) {
                     var17 = 1346629501 ^ var10;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   public static boolean isSneaking() {
      int var10 = 2006143076;
      if (f2183.currentScreen == null) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1130724573) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 48824568) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1442864815
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1130724573
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1368086264
            );

            throw new IllegalAccessException("double");
         }

         var10 = 1739963918;
         if (C218.isKeyDown(f2183.gameSettings.keyBindSneak.getKeyCode())) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1034809459) {
               var10 = 1949683697;
               byte var7 = 1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1582399605) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1582399605) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1885224527);

                  throw new RuntimeException("double");
               }

               var10 = 1400778364;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 29632878) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var11) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                     case -1678674974:
                        var10 = m2196(var10, 1662518601);
                        break;
                     case 48824568:
                        var10 = 1665475926;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -2093917783) {
                  int var19 = 721590303 ^ var10;
                  return (boolean)var7;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1034809459) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1700881318 ^ var10)) {
                  int var10000 = 1570155641 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -2093917783 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (260669892 ^ var10)) {
                     var10000 = 842257100 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -618292912 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1627093020 ^ var10)) {
                        var10000 = 637381665 ^ var10;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1678674974 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (365621362 ^ var10)) {
                           var10000 = 1495925278 ^ var10;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }

         var10 = 1267843821;
      } else {
         var10 = m2196(var10, 1006801545);
      }

      byte var22 = (byte)(1267843821 ^ var10);
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1552815978) {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1552815978) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (2059819059 ^ var10));

         int var21 = 702107816 ^ var10;
         throw new RuntimeException("double");
      } else {
         int var20 = 1358262727 ^ var10;
         return (boolean)var22;
      }
   }

   public static boolean isMovingLeft() {
      int var10;
      label114: {
         label134: {
            var10 = 1619550499;
            if (f2183.currentScreen == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 71502107) {
                  break label134;
               }

               var10 = 1923939016;
               if (C218.isKeyDown(f2183.gameSettings.keyBindLeft.getKeyCode())) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1788357053) {
                     break label114;
                  }

                  var10 = 1579036528;
                  byte var7 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -252609662) {
                     break label134;
                  }

                  label106:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                        case 106571255:
                           var10 = 1540164542;
                           break label106;
                        case 196799336:
                        default:
                           break label114;
                        case 597767094:
                           break label106;
                        case 1551022542:
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 31268109) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var11) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                        case -563585550:
                           var10 ^= 1425396021;
                           break;
                        case 123344778:
                           var10 ^= 1339267194;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2043073624) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2043073624) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (575464793 ^ var10)) {
                              int var13 = 2125312698 ^ var10;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -563585550 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (503221686 ^ var10)) {
                                 var13 = 1674758995 ^ var10;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                        case 226371669:
                           int var10000 = 1020976051 ^ var10;
                           return (boolean)var7;
                        case 1196678480:
                        default:
                           break label134;
                        case 1622338267:
                           return (boolean)var7;
                        case 1859944703:
                     }
                  }
               }

               var10 = m2196(var10, 386902981);
            } else {
               var10 = m2196(var10, 86716462);
            }

            byte var21 = (byte)(1705201933 ^ var10);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 756713579) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 756713579) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (2018036726 ^ var10));

               int var20 = 1692664298 ^ var10;
               throw new IllegalAccessException("double");
            }

            int var19 = 1447120949 ^ var10;
            return (boolean)var21;
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1626338879) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (246813972 ^ var10)) {
               int var16 = 1663468906 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 71502107 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1087281712 ^ var10)) {
                  var16 = 455876972 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -252609662 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (522010849 ^ var10)) {
                     var16 = 642895672 ^ var10;
                     throw new IOException();
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1788357053) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (283901657 ^ var10));

      int var15 = 1301311536 ^ var10;
      throw new IOException("double");
   }

   public static boolean isMovingRight() {
      int var10 = 1835599919;
      if (f2183.currentScreen == null) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1799897467) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1799897467) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 3417214);

            throw new IllegalAccessException("double");
         }

         var10 = 604493392;
         if (C218.isKeyDown(f2183.gameSettings.keyBindRight.getKeyCode())) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 540979841) {
               var10 = 869834268;
               byte var7 = 1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1631260447) {
                  var10 = 1007136309;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 72277377) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var11) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                        case -1796017029:
                           var10 = 1288618944;
                           break;
                        case -532844119:
                           var10 = 39269242;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 314153936) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 314153936) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (152854221 ^ var10));

                        int var18 = 433975397 ^ var10;
                        throw new RuntimeException("double");
                     }

                     m2196(var10, 1232632156);
                     return (boolean)var7;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1501188402) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1241034482 ^ var10)) {
                  int var10000 = 546457426 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1631260447 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1855563051 ^ var10)) {
                     var10000 = 916935695 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 540979841 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1571095806 ^ var10)) {
                        var10000 = 2060914706 ^ var10;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }

         var10 = 772456755;
      } else {
         var10 = m2196(var10, 1130613020);
      }

      byte var21 = (byte)(772456755 ^ var10);
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1884686745) {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1884686745) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (2094487799 ^ var10));

         int var20 = 1494271621 ^ var10;
         throw new IllegalAccessException("double");
      } else {
         int var19 = 1696959253 ^ var10;
         return (boolean)var21;
      }
   }

   public static boolean isAttacking() {
      int var13;
      label102: {
         var13 = 1500554919;
         if (f2183.currentScreen == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -880462534) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -880462534) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1645392606);

               throw new RuntimeException("double");
            }

            var13 = 686351300;
            if (C218.isKeyDown(f2183.gameSettings.keyBindAttack.getKeyCode())) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1195843105) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1195843105) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1039500473);

                  throw new IOException("double");
               }

               var13 = 986637965;
               byte var7 = 1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -696830871) {
                  var13 = 1230034223;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 235721819) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var11) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                        case 1250339194:
                           var13 = 441686256;
                           break;
                        case 1436211106:
                           var13 = m2196(var13, 1356907012);
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -761477248) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -761477248) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (1533867319 ^ var13));

                        int var16 = 294787075 ^ var13;
                        throw new IllegalAccessException("double");
                     }

                     int var10000 = 1117402662 ^ var13;
                     return (boolean)var7;
                  }
               }
               break label102;
            }

            var13 = m2196(var13, 242964112);
         } else {
            var13 = 647214420;
         }

         byte var23 = (byte)(647214420 ^ var13);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 882748065) {
            int var22 = 2119834498 ^ var13;
            return (boolean)var23;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1250339194) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (975260025 ^ var13)) {
            int var17 = 430156767 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 882748065 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1330222097 ^ var13)) {
               var17 = 138895475 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1436211106 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (72390242 ^ var13)) {
                  var17 = 732187640 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -968001870 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (45572452 ^ var13)) {
                     var17 = 550016858 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -696830871 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1123282273 ^ var13)) {
                        var17 = 1454379727 ^ var13;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean isUsingItem() {
      int var10;
      label126: {
         var10 = 1052915083;
         if (f2183.currentScreen == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -166613927) {
               break label126;
            }

            var10 = 2053722547;
            if (C218.isKeyDown(f2183.gameSettings.keyBindUseItem.getKeyCode())) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -750088805) {
                  var10 = 1537185470;
                  byte var7 = 1;
                  label102:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -587418126) {
                     label110:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                           case 25522063:
                              var10 = 1767061616;
                           case 782471870:
                              break label110;
                           case 1422100850:
                              break;
                           case 1486663729:
                           default:
                              break label102;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 202462218) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var11) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                           case -376728720:
                              var10 = 614297497 ^ var10;
                              break;
                           case 1251591043:
                              var10 = 1358898567 ^ var10;
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -849285191) {
                        label95:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                              case 264061858:
                                 int var18 = 2011885043 ^ var10;
                                 return (boolean)var7;
                              case 741757537:
                                 return (boolean)var7;
                              case 1467841765:
                                 break;
                              case 1909877006:
                              default:
                                 break label95;
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -849285191) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1292590180 ^ var10)) {
                           int var15 = 1599753958 ^ var10;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1251591043 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1500419465 ^ var10)) {
                              var15 = 2092231770 ^ var10;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -376728720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (206223206 ^ var10)) {
                                 var15 = 1659817247 ^ var10;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -587418126) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (648849488 ^ var10)) {
                     int var10000 = 1192739 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -750088805 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1793851174 ^ var10)) {
                        var10000 = 775711693 ^ var10;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            var10 = m2196(var10, 212151296);
         } else {
            label124:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                  case 160987519:
                     var10 = 1993113011;
                  case 345979537:
                     break label124;
                  case 742910957:
                     break;
                  case 1612553569:
                  default:
                     break label126;
               }
            }
         }

         byte var23 = (byte)(1993113011 ^ var10);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1234965093) {
            int var22 = 948604343 ^ var10;
            return (boolean)var23;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1234965093) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (913109705 ^ var10)) {
            int var19 = 1413725200 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1916239906 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (714491004 ^ var10)) {
               var19 = 165086382 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -166613927 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1895825699 ^ var10)) {
                  var19 = 253957546 ^ var10;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   public static boolean canFly(float var0) {
      int var53;
      label329: {
         label328: {
            label359: {
               label326: {
                  label325: {
                     label324: {
                        var53 = 2098086390;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -395178061) {
                           var53 = 1888557631;
                           if (f2183.thePlayer.capabilities.allowFlying) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var53)) {
                                    case 169431627:
                                       var53 = 957163480;
                                       return (boolean)((byte)(957163480 ^ var53));
                                    case 703954619:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -1308259486) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 1886080691);

                                       throw new IOException("double");
                                    case 838928418:
                                       return (boolean)((byte)(957163480 ^ var53));
                                    case 1776471471:
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -2071408133) {
                              break label324;
                           }

                           var53 = 1088533877;
                           if (f2183.thePlayer.capabilities.disableDamage) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var53)) {
                                    case 175654686:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -932626751) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 1031390959);

                                       throw new IOException("double");
                                    case 229969779:
                                       var53 = 957163480;
                                       return (boolean)((byte)(957163480 ^ var53));
                                    case 1406560701:
                                       return (boolean)((byte)(957163480 ^ var53));
                                    case 1814947828:
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 118336426) {
                              break label324;
                           }

                           var53 = 78177070;
                           EntityPlayerSP var16 = f2183.thePlayer;
                           Potion var2 = Potion.jump;
                           PotionEffect var5 = var16.getActivePotionEffect(var2);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 625416560) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 625416560) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 690274583);

                              throw new RuntimeException("double");
                           }

                           var53 = 2122387904;
                           float var38;
                           if (var5 != null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -200765949) {
                                 break label329;
                              }

                              var53 = 1208439940;
                              int var36 = var5.getAmplifier();
                              byte var47 = 1;
                              var38 = var36 + var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 1077584930) {
                                 break label324;
                              }

                              label309:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var53)) {
                                    case 193887160:
                                       var53 = 1463353295;
                                       break label309;
                                    case 1006778839:
                                       break;
                                    case 1413572926:
                                    default:
                                       break label326;
                                    case 1533259074:
                                       break label309;
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var53) != 150878361) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var52) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var53)) {
                                    case -1178075526:
                                       var53 ^= 1560847920;
                                       break;
                                    case 1417595995:
                                       var53 = m2196(var53, 1623162996);
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 1367527416) {
                                 break label359;
                              }

                              label301:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var53)) {
                                    case 62760046:
                                       var53 ^= 137596922;
                                    case 913330012:
                                       break label301;
                                    case 1345068481:
                                    default:
                                       break label359;
                                    case 1910120471:
                                 }
                              }
                           } else {
                              label318:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var53)) {
                                    case 85617893:
                                       var53 = 481245927;
                                       break label318;
                                    case 973393471:
                                       break;
                                    case 1270086208:
                                       break label318;
                                    case 1455214336:
                                    default:
                                       break label325;
                                 }
                              }

                              var38 = 0.0F;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -444999880) {
                                 break label326;
                              }

                              var53 ^= 514649314;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 270446632) {
                              break label359;
                           }

                           var53 = 835705292 ^ var53;
                           float var7 = f2183.thePlayer.fallDistance;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -1637843383) {
                              break label328;
                           }

                           label336: {
                              var53 ^= 877076927;
                              double var24 = f2183.thePlayer.motionY;
                              double var79;
                              if (((var79 = var24 - -0.67) == 0.0 ? 0 : (var79 < 0.0 ? -1 : 1)) >= (126561910 ^ var53)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 1012495280) {
                                    break label328;
                                 }

                                 var53 = 873212207 ^ var53;
                                 if (isAirBelow() == (864487257 ^ var53)) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var53)) {
                                          case 64335291:
                                             var53 ^= 252724868;
                                          case 1138129922:
                                             break label336;
                                          case 1532227283:
                                          default:
                                             break label329;
                                          case 1967488995:
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -1674036535) {
                                    break label359;
                                 }

                                 var53 ^= 1061865899;
                              } else {
                                 var53 = m2196(var53, 189194372);
                              }

                              float var44 = (float)f2183.thePlayer.motionY;
                              var7 -= var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 1718515600) {
                                 break label359;
                              }

                              var53 ^= 811241263;
                           }

                           float var31 = var7 - var0;
                           if (MathHelper.ceiling_float_int(var31 - var38) <= (1016545757 ^ var53)) {
                              var53 = 1201657243 ^ var53;
                              byte var80 = (byte)(2064159814 ^ var53);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -666590669) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -666590669) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != (306437569 ^ var53));

                                 int var64 = 882629150 ^ var53;
                                 throw new RuntimeException("double");
                              }

                              int var63 = 1753504348 ^ var53;
                              return (boolean)var80;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -457568535) {
                              break label325;
                           }

                           var53 = 674965425 ^ var53;
                           byte var34 = (byte)(346842733 ^ var53);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -1520225440) {
                              var53 = 690734650 ^ var53;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var53) != 121043745) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var51) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var53)) {
                                    case -1308259486:
                                       var53 = m2196(var53, 1267258120);
                                       break;
                                    case -331545935:
                                       var53 = 542097970 ^ var53;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -297594080) {
                                 int var60 = 239381630 ^ var53;
                                 return (boolean)var34;
                              }
                              break label359;
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -1520225440) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (641237813 ^ var53)) {
                              int var58 = 64326675 ^ var53;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -395178061 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (191827812 ^ var53)) {
                                 var58 = 1801539427 ^ var53;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -2071408133) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (940607231 ^ var53)) {
                           int var75 = 559230562 ^ var53;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 1417595995 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (289044522 ^ var53)) {
                              var75 = 158302149 ^ var53;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 1077584930 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1034328755 ^ var53)) {
                                 var75 = 837674042 ^ var53;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 118336426 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (823800891 ^ var53)) {
                                    var75 = 1346573774 ^ var53;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -457568535) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1164130823 ^ var53)) {
                        int var61 = 461019210 ^ var53;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -331545935 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1086033159 ^ var53)) {
                           var61 = 2143462282 ^ var53;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -444999880) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != (1034339611 ^ var53));

               int var10000 = 1543008665 ^ var53;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -1671008048) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1250866094 ^ var53)) {
                  int var67 = 1119808657 ^ var53;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -297594080 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (805387779 ^ var53)) {
                     var67 = 1067726271 ^ var53;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -1178075526 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1931756386 ^ var53)) {
                        var67 = 430107862 ^ var53;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 1367527416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1183948212 ^ var53)) {
                           var67 = 443741363 ^ var53;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 270446632 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1578890431 ^ var53)) {
                              var67 = 1287573455 ^ var53;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -1674036535 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (740353763 ^ var53)) {
                                 var67 = 304405277 ^ var53;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 1718515600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (977022658 ^ var53)) {
                                    var67 = 1320631711 ^ var53;
                                    throw new RuntimeException();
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 1012495280) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (761402086 ^ var53)) {
               int var65 = 856869860 ^ var53;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -1637843383 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (766331831 ^ var53)) {
                  var65 = 1586408312 ^ var53;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -200765949) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != (1237605412 ^ var53));

      int var74 = 1322135307 ^ var53;
      throw new IllegalAccessException("double");
   }

   public static boolean canFly(int var0) {
      int var47 = 161026072;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1288208576) {
         var47 = 518000896;
         if (f2183.thePlayer.capabilities.allowFlying) {
            var47 = 523291253;
            return (boolean)((byte)(523291253 ^ var47));
         } else {
            label251: {
               label274: {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -150960128) {
                     var47 = 1913740295;
                     if (f2183.thePlayer.capabilities.disableDamage) {
                        var47 = 523291253;
                        return (boolean)((byte)(523291253 ^ var47));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1869946821) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1869946821) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 2019553322);

                        throw new IOException("double");
                     }

                     var47 = 1726699001;
                     int var6 = MathHelper.floor_double(f2183.thePlayer.posY);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 928690123) {
                        break label274;
                     }

                     var47 = 1948912234;
                     int var7 = 0;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1588571309) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1588571309) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 2045613369);

                        throw new RuntimeException("double");
                     }

                     var47 = 1607371581;

                     label248:
                     while (true) {
                        if (var7 > var0) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                 case 161509896:
                                    var47 ^= 1243529806;
                                    return (boolean)((byte)(365971826 ^ var47));
                                 case 1331695380:
                                    return (boolean)((byte)(365971826 ^ var47));
                                 case 1563623678:
                                    break;
                                 case 1763939640:
                                 default:
                                    break label248;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -25929238) {
                           break label274;
                        }

                        var47 = 1106881382 ^ var47;
                        int var8 = var6 - var7;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -239533352) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -239533352) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1735371106 ^ var47));

                           int var63 = 1962558293 ^ var47;
                           throw new RuntimeException("double");
                        }

                        var47 = 1720727269 ^ var47;
                        if (var8 < (2024216254 ^ var47)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -986139149) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -986139149) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (666198506 ^ var47));

                              int var62 = 646246296 ^ var47;
                              throw new RuntimeException("double");
                           }

                           var47 = 1127372869 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -592807975) {
                              label206:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                    case 57766547:
                                       var47 ^= 1555075307;
                                       break label206;
                                    case 327206722:
                                       break;
                                    case 989826873:
                                       break label206;
                                    case 1377030236:
                                    default:
                                       break label251;
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 131676442) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var48) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                    case -1486510862:
                                       var47 ^= 1848631871;
                                       break;
                                    case 959377539:
                                       var47 = m2196(var47, 1575389361);
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -702892791) {
                                 var47 = m2196(var47, 789782482);
                                 return (boolean)((byte)(365971826 ^ var47));
                              }
                              break label251;
                           }
                           break;
                        }

                        var47 = 1985822695 ^ var47;
                        WorldClient var28 = f2183.theWorld;
                        double var39 = f2183.thePlayer.posX;
                        double var41 = var8;
                        double var44 = f2183.thePlayer.posZ;
                        BlockPos var37 = new BlockPos(var39, var41, var44);
                        IBlockState var29 = var28.getBlockState(var37);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 2010204872) {
                           break;
                        }

                        var47 ^= 1189525907;
                        Block var9 = var29.getBlock();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1088718418) {
                           break label274;
                        }

                        var47 ^= 1313333308;
                        if (var9 instanceof BlockAir == (106655990 ^ var47)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 853247920) {
                              var47 = 1673708249 ^ var47;
                              return (boolean)((byte)(1704571439 ^ var47));
                           }
                           break label251;
                        }

                        var47 = m2196(var47, 1413831590);
                        var7 += 1377708881 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1863230846) {
                           break label251;
                        }

                        var47 = m2196(var47, 1747460519);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 13143816) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var49) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                              case -776972359:
                                 var47 = 1428682260 ^ var47;
                                 break;
                              case -82271574:
                                 var47 = 812837046 ^ var47;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 2022696731) {
                              break;
                           }

                           var47 = m2196(var47, 819951582);
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -82271574) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (224569181 ^ var47)) {
                        int var64 = 2015292867 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1486510862 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1535970079 ^ var47)) {
                           var64 = 1517305160 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -150960128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1089268481 ^ var47)) {
                              var64 = 426855355 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 2022696731 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1649811640 ^ var47)) {
                                 var64 = 408440746 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 2010204872 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1759496912 ^ var47)
                                    )
                                  {
                                    var64 = 968886813 ^ var47;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -592807975
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1637225406 ^ var47)) {
                                       var64 = 24010387 ^ var47;
                                       throw new RuntimeException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 959377539) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (34951151 ^ var47)) {
                     int var70 = 143507158 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 928690123 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1585578459 ^ var47)) {
                        var70 = 1309587951 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1088718418 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1770188542 ^ var47)) {
                           var70 = 765227912 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -25929238 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1615485576 ^ var47)) {
                              var70 = 927569975 ^ var47;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -108637272) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1144860640 ^ var47)) {
                  int var10000 = 320070543 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 853247920 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1264581381 ^ var47)) {
                     var10000 = 1958782490 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1863230846 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1832691948 ^ var47)) {
                        var10000 = 1016484925 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -702892791 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (704662410 ^ var47)) {
                           var10000 = 2061643145 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 751669627 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1446143011 ^ var47)) {
                              var10000 = 1815817816 ^ var47;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1288208576) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 151378921);

         throw new IOException("double");
      }
   }

   public static boolean isInWater() {
      int var16 = 1489924990;
      if (f2183.thePlayer != null) {
         m2196(var16, 1282313214);
         AxisAlignedBB var11 = f2183.thePlayer.getEntityBoundingBox();
         return checkInWater(var11.expand(-1.0E-6, 0.0, -1.0E-6));
      } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -965501966) {
         return false;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1526217728) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 607565304
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -965501966
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 614212423
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1999874200
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 262171174
         );

         throw new IOException();
      }
   }

   public static boolean checkInWater(AxisAlignedBB var0) {
      int var79;
      label499: {
         label442: {
            label441: {
               label440: {
                  label488: {
                     label438: {
                        label489: {
                           label436: {
                              label461: {
                                 var79 = 2121291561;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -209536693) {
                                    var79 = 851163831;
                                    if (f2183.thePlayer == null) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                             case 38505337:
                                                var79 = 104501106;
                                                return (boolean)((byte)(104501106 ^ var79));
                                             case 142647995:
                                             default:
                                                break label461;
                                             case 450856521:
                                                break;
                                             case 1995828259:
                                                return (boolean)((byte)(104501106 ^ var79));
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1780623943) {
                                       var79 = 175966499;
                                       if (f2183.theWorld == null) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                case 72502222:
                                                   var79 = 104501106;
                                                   return (boolean)((byte)(104501106 ^ var79));
                                                case 536235574:
                                                   break;
                                                case 1052040009:
                                                   return (boolean)((byte)(104501106 ^ var79));
                                                case 2021354243:
                                                default:
                                                   break label436;
                                             }
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1407731992) {
                                          break label489;
                                       }

                                       var79 = 819645890;
                                       if (var0 == null) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -2032767471) {
                                             var79 = 104501106;
                                             return (boolean)((byte)(104501106 ^ var79));
                                          }
                                          break label499;
                                       }

                                       label432:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                             case 245882493:
                                                var79 = 1316089309;
                                                break label432;
                                             case 414733983:
                                             default:
                                                break label438;
                                             case 993718709:
                                                break label432;
                                             case 1378260684:
                                          }
                                       }

                                       int var8 = MathHelper.floor_double(var0.minX);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1938779882) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1938779882) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (115204013 ^ var79)) {
                                                int var104 = 1827845554 ^ var79;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 609455496
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1498894792 ^ var79)) {
                                                   var104 = 1177771604 ^ var79;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }

                                       var79 = 1680801062 ^ var79;
                                       double var27 = var0.maxX;
                                       int var9 = MathHelper.floor_double(var27 + 1.0);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1392019417) {
                                          break label488;
                                       }

                                       var79 ^= 1788103496;
                                       int var10 = MathHelper.floor_double(var0.minY);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 106618266) {
                                          break label489;
                                       }

                                       var79 = 1019572806 ^ var79;
                                       double var37 = var0.maxY;
                                       int var11 = MathHelper.floor_double(var37 + 1.0);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -529444949) {
                                          break label440;
                                       }

                                       var79 = 1712441828 ^ var79;
                                       int var12 = MathHelper.floor_double(var0.minZ);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -788594552) {
                                          break label461;
                                       }

                                       var79 ^= 681699724;
                                       double var47 = var0.maxZ;
                                       int var13 = MathHelper.floor_double(var47 + 1.0);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1779413783) {
                                          break label461;
                                       }

                                       var79 ^= 353979081;
                                       int var14 = var8;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1027218081) {
                                          break label441;
                                       }

                                       var79 = 1325265184 ^ var79;

                                       label425:
                                       while (true) {
                                          if (var14 >= var9) {
                                             var79 = 186094891 ^ var79;
                                             return (boolean)((byte)(1649223519 ^ var79));
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1255510947) {
                                             break label442;
                                          }

                                          var79 = 935636562 ^ var79;
                                          int var15 = var10;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -185540302) {
                                             break label436;
                                          }

                                          var79 ^= 1643445061;

                                          label423:
                                          while (var15 < var11) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -78169319) {
                                                break label488;
                                             }

                                             var79 = 398985227 ^ var79;
                                             int var16 = var12;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1159166785) {
                                                break label440;
                                             }

                                             for (var79 = 226771484 ^ var79; var16 < var13; var79 = m2196(var79, 1192910773)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 691366817) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 691366817) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (2126563656 ^ var79));

                                                   int var87 = 659113626 ^ var79;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var79 ^= 647333298;
                                                WorldClient var60 = f2183.theWorld;
                                                BlockPos var69 = new BlockPos(var14, var15, var16);
                                                Block var17 = var60.getBlockState(var69).getBlock();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 496584240) {
                                                   break label461;
                                                }

                                                var79 = 755136356 ^ var79;
                                                if (var17 instanceof BlockLiquid != (783376290 ^ var79)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1972043025) {
                                                      var79 = 972877902 ^ var79;
                                                      return (boolean)((byte)(390967277 ^ var79));
                                                   }

                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1972043025) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (96138729 ^ var79));

                                                   int var86 = 417059258 ^ var79;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var79 = m2196(var79, 1449583093);
                                                var16 += 2027404886 ^ var79;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -960630085) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -960630085) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (1056161735 ^ var79));

                                                   int var10000 = 1609368743 ^ var79;
                                                   throw new IOException("double");
                                                }

                                                label319:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                      case 170031135:
                                                         var79 ^= 1279454369;
                                                         break label319;
                                                      case 458102583:
                                                      default:
                                                         break label442;
                                                      case 1628292887:
                                                         break label319;
                                                      case 1744378376:
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 98657321) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var78) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                      case -1532323919:
                                                         var79 = 1453957175 ^ var79;
                                                         break;
                                                      case 10388850:
                                                         var79 = m2196(var79, 573514351);
                                                         break;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 300389899) {
                                                      break label440;
                                                   }
                                                }
                                             }

                                             label391:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                   case 133879094:
                                                      var79 ^= 1397395322;
                                                      break label391;
                                                   case 1368003799:
                                                   default:
                                                      break label425;
                                                   case 1603351239:
                                                      break;
                                                   case 1933788139:
                                                      break label391;
                                                }
                                             }

                                             var15 += 1986798095 ^ var79;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1285484429) {
                                                break label488;
                                             }

                                             var79 = 1650029079 ^ var79;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 120020741) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var77) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                   case -1582661432:
                                                      var79 = m2196(var79, 1625821089);
                                                      break;
                                                   case 10071403:
                                                      var79 = 349071893 ^ var79;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1494549053) {
                                                   break label425;
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                      case 40672681:
                                                         var79 ^= 1270331611;
                                                      case 783454397:
                                                         continue label423;
                                                      case 1364979297:
                                                         break;
                                                      case 1548018695:
                                                      default:
                                                         break label441;
                                                   }
                                                }
                                             }
                                          }

                                          var79 = m2196(var79, 1373924848);
                                          var14 += 1854835346 ^ var79;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1953780891) {
                                             break label499;
                                          }

                                          label302:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                case 85807054:
                                                   break;
                                                case 104088306:
                                                   var79 ^= 213346474;
                                                case 309999110:
                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 240141431) {
                                                         throw null;
                                                      }

                                                      throw new IOException();
                                                   } catch (IOException var76) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                         case 298783179:
                                                            var79 ^= 1036575773;
                                                            break label302;
                                                         case 609455496:
                                                            var79 ^= 1534818197;
                                                            break label302;
                                                         default:
                                                            throw new RuntimeException("Error in hash");
                                                      }
                                                   }
                                                case 513271769:
                                                default:
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 836008848) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (342384790 ^ var79));

                                                   int var92 = 224731129 ^ var79;
                                                   throw new IOException("double");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -7851742) {
                                             break label438;
                                          }

                                          var79 = 917222480 ^ var79;
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -209536693) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (387152053 ^ var79)) {
                                       int var88 = 1853432209 ^ var79;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1780623943
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1418028572 ^ var79)) {
                                          var88 = 263732723 ^ var79;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1494549053
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (229617643 ^ var79)) {
                                             var88 = 363737729 ^ var79;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 10388850
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1692246475 ^ var79)) {
                                                var88 = 1814899293 ^ var79;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1779413783) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (366425050 ^ var79)) {
                                    int var112 = 251800954 ^ var79;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -788594552
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (119019938 ^ var79)) {
                                       var112 = 865992569 ^ var79;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 496584240
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1372932994 ^ var79)) {
                                          var112 = 669385554 ^ var79;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -185540302) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (219871955 ^ var79));

                           int var111 = 713607986 ^ var79;
                           throw new RuntimeException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1407731992) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (266678816 ^ var79)) {
                              int var109 = 556383522 ^ var79;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 106618266 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1056992548 ^ var79)) {
                                 var109 = 1516577448 ^ var79;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -7851742) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (2096140354 ^ var79));

                     int var93 = 608261428 ^ var79;
                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1532323919) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (367161842 ^ var79)) {
                        int var100 = 730020993 ^ var79;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -78169319 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1522129219 ^ var79)) {
                           var100 = 81977582 ^ var79;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1392019417 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (512745098 ^ var79)) {
                              var100 = 217919126 ^ var79;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1285484429 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1425983180 ^ var79)) {
                                 var100 = 141931511 ^ var79;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1159166785) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (129674509 ^ var79)) {
                     int var97 = 44140170 ^ var79;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 300389899 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1921033486 ^ var79)) {
                        var97 = 1217067442 ^ var79;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -529444949 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1175406628 ^ var79)) {
                           var97 = 970389640 ^ var79;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1027218081) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1175708935 ^ var79)) {
                  int var95 = 48519946 ^ var79;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 10071403 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (204026 ^ var79)) {
                     var95 = 219171609 ^ var79;
                     throw new IOException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1255510947) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (899957883 ^ var79));

         int var94 = 444115866 ^ var79;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1953780891) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (403368569 ^ var79)) {
            int var106 = 66394811 ^ var79;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 298783179 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (819177838 ^ var79)) {
               var106 = 668782615 ^ var79;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -2032767471 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (808823160 ^ var79)) {
                  var106 = 2037465770 ^ var79;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   public static boolean canMove(double var0, double var2) {
      int var13 = 907667749;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1328592599) {
         return canMove(var0, var2, -1.0);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1081427624) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1363446978
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1328592599
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1032391237
         );

         throw new IOException();
      }
   }

   public static boolean canMove(double var0, double var2, double var4) {
      int var26 = 600882476;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 512092513) {
         var26 = 702463147;
         AxisAlignedBB var16 = f2183.thePlayer.getEntityBoundingBox();
         AxisAlignedBB var14 = var16.offset(var0, var4, var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1324737881) {
            WorldClient var19 = f2183.theWorld;
            EntityPlayerSP var23 = f2183.thePlayer;
            return var19.getCollidingBoundingBoxes(var23, var14).isEmpty();
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1324737881) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1160712634 ^ var26)) {
            int var10000 = 1321243503 ^ var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 512092513 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (206162028 ^ var26)) {
               var10000 = 2025120087 ^ var26;
               throw new IOException();
            }
         }
      }
   }

   public static boolean isAirBelow() {
      int var20 = 873786131;
      AxisAlignedBB var10 = f2183.thePlayer.getEntityBoundingBox();
      AxisAlignedBB var8 = var10.offset(0.0, -1.0, 0.0);
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1599645543) {
         WorldClient var13 = f2183.theWorld;
         EntityPlayerSP var17 = f2183.thePlayer;
         return var13.getCollidingBoundingBoxes(var17, var8).isEmpty();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1847541951) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 847018829
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1599645543
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 464181174
         );

         throw new IllegalAccessException();
      }
   }

   public static boolean isAirAbove() {
      int var20 = 302484095;
      AxisAlignedBB var10 = f2183.thePlayer.getEntityBoundingBox();
      AxisAlignedBB var8 = var10.offset(0.0, 1.0, 0.0);
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1875094536) {
         WorldClient var13 = f2183.theWorld;
         EntityPlayerSP var17 = f2183.thePlayer;
         return var13.getCollidingBoundingBoxes(var17, var8).isEmpty();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 156995971) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 562843974
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1875094536
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1228018894
         );

         throw new IOException();
      }
   }

   public static boolean canReach(BlockPos var0, double var1) {
      int var27 = 1865939248;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 2042612099) {
         var27 = 1365799899;
         double var11 = f2183.thePlayer.posX;
         double var14 = f2183.thePlayer.posY;
         EntityPlayerSP var18 = f2183.thePlayer;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1958502694) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1958502694) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 140177927);

            throw new IOException("double");
         }

         var27 = 1471797294;
         double var20 = var18.getEyeHeight();
         double var16 = var14 + var20;
         double var24 = f2183.thePlayer.posZ;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1110523534) {
            return isBlockWithinReach(var0, var11, var16, var24, var1);
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1110523534) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (756735281 ^ var27)) {
            int var10000 = 1623362622 ^ var27;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1841419515 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (2113114 ^ var27)) {
               var10000 = 1284205934 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 2042612099 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (604152611 ^ var27)) {
                  var10000 = 2127176588 ^ var27;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public static boolean isBlockWithinReach(BlockPos var0, double var1, double var3, double var5, double var7) {
      int var27 = 1912892314;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1876730669) {
         var27 = 1761962177;
         double var20 = var0.distanceSqToCenter(var1, var3, var5);
         double var24 = Math.pow(var7, 2.0);
         if (!(var20 < var24)) {
            var27 = 962970391;
            boolean var35 = false;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -886171463) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -886171463) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 40464729);

               throw new IOException("double");
            }

            return var35;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1210795531) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1210795531) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 575574605);

            throw new IllegalAccessException("double");
         }

         var27 = 389536712;
         boolean var23 = true;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1178673600) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1178673600) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1656987900
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -894492902
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 100266465
            );

            throw new IOException("double");
         }

         var27 = m2196(var27, 328980424);

         try {
            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27) != 73486316) {
               throw null;
            }

            throw new IOException();
         } catch (IOException var28) {
            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27)) {
               case -1877403935:
                  var27 = 103975430 ^ var27;
                  break;
               case 627073024:
                  var27 = 815637722 ^ var27;
                  break;
               default:
                  throw new IOException("Error in hash");
            }
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1584576815) {
            m2196(var27, 1835289401);
            return var23;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1584576815) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (223458930 ^ var27)) {
            int var10000 = 1863422016 ^ var27;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 627073024 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1793320977 ^ var27)) {
               var10000 = 1375954650 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1876730669 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (137741370 ^ var27)) {
                  var10000 = 812989678 ^ var27;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public static void attackEntity(Entity var0) {
      int var258;
      label1130: {
         label1129: {
            label1128: {
               label1127: {
                  label1126: {
                     label1125: {
                        label1220: {
                           label1123: {
                              label1222: {
                                 label1120: {
                                    label1119: {
                                       label1118: {
                                          label1117: {
                                             label1116: {
                                                label1115: {
                                                   label1114: {
                                                      label1113: {
                                                         label1112: {
                                                            label1111: {
                                                               label1110: {
                                                                  label1109: {
                                                                     var258 = 120935784;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 967486272) {
                                                                        var258 = 1046358398;
                                                                        if (!var0.canAttackWithItem()) {
                                                                           m2196(var258, 825166315);
                                                                           return;
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -219067407) {
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -219067407) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 2147379762);

                                                                           throw new IllegalAccessException("double");
                                                                        }

                                                                        var258 = 1215014729;
                                                                        EntityPlayerSP var148 = f2183.thePlayer;
                                                                        if (var0.hitByEntity(var148)) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1130183242) {
                                                                              return;
                                                                           }
                                                                        } else {
                                                                           label1135: {
                                                                              var258 = m2196(var258, 1275451779);
                                                                              EntityPlayerSP var25 = f2183.thePlayer;
                                                                              IAttribute var149 = SharedMonsterAttributes.attackDamage;
                                                                              IAttributeInstance var26 = var25.getEntityAttribute(var149);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 594802256) {
                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1766862494) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1290135665 ^ var258)) {
                                                                                       int var371 = 1914127990 ^ var258;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 594802256
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (122950339 ^ var258)) {
                                                                                          var371 = 1260148075 ^ var258;
                                                                                          throw new RuntimeException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              var258 = 1901818252 ^ var258;
                                                                              float var8 = (float)var26.getAttributeValue();
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1448576461) {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1448576461) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != (1730299838 ^ var258));

                                                                                 int var370 = 993617906 ^ var258;
                                                                                 throw new IOException("double");
                                                                              }

                                                                              var258 = 1121886331 ^ var258;
                                                                              EntityPlayerSP var31 = f2183.thePlayer;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1084392983) {
                                                                                 break label1109;
                                                                              }

                                                                              var258 = 794288901 ^ var258;
                                                                              ItemStack var32 = var31.getHeldItem();
                                                                              EnumCreatureAttribute var206;
                                                                              if (var0 instanceof EntityLivingBase != (414993464 ^ var258)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -975019584) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -975019584) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != (1318480210 ^ var258));

                                                                                    int var280 = 1691657393 ^ var258;
                                                                                    throw new IOException("double");
                                                                                 }

                                                                                 var258 = 2019293826 ^ var258;
                                                                                 EntityLivingBase var153 = (EntityLivingBase)var0;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 121484755) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 121484755) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != (882529906 ^ var258));

                                                                                    int var279 = 1681933019 ^ var258;
                                                                                    throw new IOException("double");
                                                                                 }

                                                                                 var258 = 892737376 ^ var258;
                                                                                 var206 = var153.getCreatureAttribute();
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1366487342) {
                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1923875809) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1502113544 ^ var258)) {
                                                                                          int var10000 = 694704679 ^ var258;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1366487342
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                == (1667240012 ^ var258)) {
                                                                                             var10000 = 2120350910 ^ var258;
                                                                                             throw new RuntimeException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 label1098:
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var258)) {
                                                                                       case 105282631:
                                                                                          var258 ^= 2045187985;
                                                                                          break label1098;
                                                                                       case 405757532:
                                                                                          break;
                                                                                       case 903173525:
                                                                                       default:
                                                                                          break label1120;
                                                                                       case 1142000626:
                                                                                          break label1098;
                                                                                    }
                                                                                 }

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var258) != 95038727) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                 } catch (RuntimeException var242) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var258)) {
                                                                                       case -1417171239:
                                                                                          var258 = 205020504 ^ var258;
                                                                                          break;
                                                                                       case 1639297625:
                                                                                          var258 = 360586952 ^ var258;
                                                                                          break;
                                                                                       default:
                                                                                          throw new IllegalAccessException("Error in hash");
                                                                                    }
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -901430247) {
                                                                                    break label1126;
                                                                                 }

                                                                                 var258 = 1789916831 ^ var258;
                                                                              } else {
                                                                                 var258 = 983020721 ^ var258;
                                                                                 var206 = EnumCreatureAttribute.UNDEFINED;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 291488841) {
                                                                                    break label1110;
                                                                                 }

                                                                                 var258 = 1909237397 ^ var258;
                                                                              }

                                                                              float var9 = EnchantmentHelper.getModifierForCreature(var32, var206);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1623527198) {
                                                                                 break label1111;
                                                                              }

                                                                              var258 = 1950334417 ^ var258;
                                                                              int var10 = EnchantmentHelper.getKnockbackModifier(f2183.thePlayer);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1053236841) {
                                                                                 break label1109;
                                                                              }

                                                                              var258 = 347123026 ^ var258;
                                                                              if (f2183.thePlayer.isSprinting() != (862473887 ^ var258)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1690143495) {
                                                                                    break label1111;
                                                                                 }

                                                                                 var258 = 1142890975 ^ var258;
                                                                                 var10 += 2004315969 ^ var258;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1145341437) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1145341437) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != (188213816 ^ var258));

                                                                                    int var281 = 1210907794 ^ var258;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }

                                                                                 var258 = 23496219 ^ var258;
                                                                              } else {
                                                                                 var258 = 1165600708 ^ var258;
                                                                              }

                                                                              float var373;
                                                                              if (((var373 = var8 - 0.0F) == 0.0F ? 0 : (var373 < 0.0F ? -1 : 1))
                                                                                 <= (1980885339 ^ var258)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1332786469) {
                                                                                    break label1117;
                                                                                 }

                                                                                 var258 = 1587952904 ^ var258;
                                                                                 float var374;
                                                                                 if (((var374 = var9 - 0.0F) == 0.0F ? 0 : (var374 < 0.0F ? -1 : 1))
                                                                                    <= (683136083 ^ var258)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1170121369) {
                                                                                       int var282 = 727358845 ^ var258;
                                                                                       return;
                                                                                    }
                                                                                    break label1115;
                                                                                 }

                                                                                 var258 = 136505374 ^ var258;
                                                                              } else {
                                                                                 var258 = m2196(var258, 1451545878);
                                                                              }

                                                                              byte var63;
                                                                              label1139: {
                                                                                 float var46 = f2183.thePlayer.fallDistance;
                                                                                 float var375;
                                                                                 if (((var375 = var46 - 0.0F) == 0.0F ? 0 : (var375 < 0.0F ? -1 : 1))
                                                                                    > (546651213 ^ var258)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 78242409) {
                                                                                       break label1127;
                                                                                    }

                                                                                    var258 = 583342368 ^ var258;
                                                                                    if (f2183.thePlayer.onGround == (38806893 ^ var258)) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 310455144) {
                                                                                          break label1135;
                                                                                       }

                                                                                       var258 = 664959823 ^ var258;
                                                                                       EntityPlayerSP var52 = f2183.thePlayer;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 798159121) {
                                                                                          break label1114;
                                                                                       }

                                                                                       var258 = 325334470 ^ var258;
                                                                                       if (var52.isOnLadder() == (915827684 ^ var258)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1263313119) {
                                                                                             break label1220;
                                                                                          }

                                                                                          var258 = 708019561 ^ var258;
                                                                                          EntityPlayerSP var55 = f2183.thePlayer;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -449874840) {
                                                                                             break label1130;
                                                                                          }

                                                                                          var258 = 848734092 ^ var258;
                                                                                          if (var55.isInWater() == (775112961 ^ var258)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1905936393) {
                                                                                                break label1129;
                                                                                             }

                                                                                             var258 = 1083118170 ^ var258;
                                                                                             EntityPlayerSP var58 = f2183.thePlayer;
                                                                                             Potion var157 = Potion.blindness;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1977801435) {
                                                                                                break label1120;
                                                                                             }

                                                                                             var258 = 714984570 ^ var258;
                                                                                             if (var58.isPotionActive(var157) == (1143052065 ^ var258)) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 554481930) {
                                                                                                   break label1109;
                                                                                                }

                                                                                                var258 = 1852652452 ^ var258;
                                                                                                if (f2183.thePlayer.ridingEntity == null) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1382376489) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                               != 1382376489
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                            != (1995649133 ^ var258)
                                                                                                      );

                                                                                                      int var283 = 1410655141 ^ var258;
                                                                                                      throw new IllegalAccessException("double");
                                                                                                   }

                                                                                                   var258 = 1037395020 ^ var258;
                                                                                                   var63 = (byte)(395954376 ^ var258);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1127332280
                                                                                                      )
                                                                                                    {
                                                                                                      break label1120;
                                                                                                   }

                                                                                                   var258 = 1668717729 ^ var258;

                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var258) != 42977126
                                                                                                         )
                                                                                                       {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new IllegalAccessException();
                                                                                                   } catch (IllegalAccessException var241) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var258)) {
                                                                                                         case -1766862494:
                                                                                                            var258 = m2196(var258, 507497385);
                                                                                                            break;
                                                                                                         case -1485135037:
                                                                                                            var258 = 939877869 ^ var258;
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new IllegalAccessException("Error in hash");
                                                                                                      }
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1733397546) {
                                                                                                      break label1118;
                                                                                                   }

                                                                                                   var258 = 517152758 ^ var258;
                                                                                                   break label1139;
                                                                                                }

                                                                                                label1078:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var258)) {
                                                                                                      case 32809997:
                                                                                                         var258 ^= 118798853;
                                                                                                         break label1078;
                                                                                                      case 96679989:
                                                                                                      default:
                                                                                                         break label1128;
                                                                                                      case 1166813156:
                                                                                                         break;
                                                                                                      case 1394039456:
                                                                                                         break label1078;
                                                                                                   }
                                                                                                }
                                                                                             } else {
                                                                                                var258 = 1769570721 ^ var258;
                                                                                             }
                                                                                          } else {
                                                                                             var258 = m2196(var258, 57368449);
                                                                                          }
                                                                                       } else {
                                                                                          label1072:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var258)) {
                                                                                                case 163792799:
                                                                                                   var258 ^= 466517348;
                                                                                                case 1234800823:
                                                                                                   break label1072;
                                                                                                case 1441156829:
                                                                                                   break;
                                                                                                case 1528282276:
                                                                                                default:
                                                                                                   break label1220;
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    } else {
                                                                                       var258 = 789066733 ^ var258;
                                                                                    }
                                                                                 } else {
                                                                                    var258 = 231549645 ^ var258;
                                                                                 }

                                                                                 var63 = (byte)(760747648 ^ var258);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1791013889) {
                                                                                    break label1112;
                                                                                 }

                                                                                 var258 = 2137078003 ^ var258;
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1849068646) {
                                                                                 var258 = 1121982122 ^ var258;
                                                                                 if (var63 != (282671321 ^ var258)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -2033596728) {
                                                                                       break label1130;
                                                                                    }

                                                                                    var258 = 1108851462 ^ var258;
                                                                                    float var376;
                                                                                    if (((var376 = var8 - 0.0F) == 0.0F ? 0 : (var376 < 0.0F ? -1 : 1))
                                                                                       > (1389265887 ^ var258)) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1770774790) {
                                                                                          while (true) {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1955266619) {
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                == (890017029 ^ var258)) {
                                                                                                int var284 = 342019667 ^ var258;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1770774790
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                      == (1676789895 ^ var258)) {
                                                                                                   var284 = 915634865 ^ var258;
                                                                                                   throw new IllegalAccessException("double");
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       var258 = 1446702999 ^ var258;
                                                                                       var8 *= 1.5F;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 665018944) {
                                                                                          break label1109;
                                                                                       }

                                                                                       var258 = 852415790 ^ var258;
                                                                                    } else {
                                                                                       var258 = 1693727417 ^ var258;
                                                                                    }
                                                                                 } else {
                                                                                    var258 = 652444095 ^ var258;
                                                                                 }

                                                                                 float var235 = var8 + var9;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1311388879) {
                                                                                    break label1113;
                                                                                 }

                                                                                 var258 = 185348154 ^ var258;
                                                                                 byte var12 = (byte)(1026984284 ^ var258);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -374060319) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -374060319) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != (1287808699 ^ var258));

                                                                                    int var352 = 16550016 ^ var258;
                                                                                    throw new RuntimeException("double");
                                                                                 }

                                                                                 var258 = 2084853604 ^ var258;
                                                                                 int var13 = EnchantmentHelper.getFireAspectModifier(f2183.thePlayer);
                                                                                 label1058:
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 194441666) {
                                                                                    var258 = 205100572 ^ var258;
                                                                                    if (var0 instanceof EntityLivingBase != (1296779300 ^ var258)) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1784299810) {
                                                                                          break label1113;
                                                                                       }

                                                                                       var258 = 1297547442 ^ var258;
                                                                                       if (var13 > (1853590 ^ var258)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 14828720) {
                                                                                             break label1116;
                                                                                          }

                                                                                          var258 = 224793743 ^ var258;
                                                                                          if (var0.isBurning() == (226122777 ^ var258)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1808982216) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1808982216
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                      != (1365306183 ^ var258)
                                                                                                );

                                                                                                int var288 = 1298643584 ^ var258;
                                                                                                throw new IOException("double");
                                                                                             }

                                                                                             var258 = 365842297 ^ var258;
                                                                                             var12 = (byte)(414454625 ^ var258);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -979330304) {
                                                                                                break label1222;
                                                                                             }

                                                                                             var258 = 183271852 ^ var258;
                                                                                             byte var161 = (byte)(307794637 ^ var258);
                                                                                             var0.setFire(var161);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1832610208) {
                                                                                                break label1110;
                                                                                             }

                                                                                             var258 = 901403201 ^ var258;
                                                                                          } else {
                                                                                             var258 = m2196(var258, 714644628);
                                                                                          }
                                                                                       } else {
                                                                                          var258 = 670992411 ^ var258;
                                                                                       }
                                                                                    } else {
                                                                                       var258 = 1789495465 ^ var258;
                                                                                    }

                                                                                    double var14 = var0.motionX;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1058407529) {
                                                                                       break label1114;
                                                                                    }

                                                                                    var258 = 1966327147 ^ var258;
                                                                                    double var16 = var0.motionY;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1769459918) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1769459918) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != (622309345 ^ var258)
                                                                                       );

                                                                                       int var346 = 1982984014 ^ var258;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }

                                                                                    var258 = 1845616532 ^ var258;
                                                                                    double var18 = var0.motionZ;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -427371631) {
                                                                                       break label1114;
                                                                                    }

                                                                                    var258 = 62127971 ^ var258;
                                                                                    DamageSource var164 = DamageSource.causePlayerDamage(f2183.thePlayer);
                                                                                    if (var0.attackEntityFrom(var164, var235) != (1063462161 ^ var258)) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -82237303) {
                                                                                          break label1116;
                                                                                       }

                                                                                       var258 = 260822273 ^ var258;
                                                                                       label1052:
                                                                                       if (var10 > (820572176 ^ var258)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -2025357183) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -2025357183) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                   != (1657539571 ^ var258)
                                                                                             );

                                                                                             int var297 = 1675482248 ^ var258;
                                                                                             throw new IllegalAccessException("double");
                                                                                          }

                                                                                          var258 = 1257775590 ^ var258;
                                                                                          float var167 = f2183.thePlayer.rotationYaw;
                                                                                          float var168 = var167 * (float) Math.PI;
                                                                                          float var169 = var168 / 180.0F;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -796487757) {
                                                                                             break label1222;
                                                                                          }

                                                                                          var258 = 2013681265 ^ var258;
                                                                                          float var170 = MathHelper.sin(var169);
                                                                                          float var210 = var10;
                                                                                          float var171 = var170 * var210;
                                                                                          double var173 = var171 * 0.5F;
                                                                                          float var223 = f2183.thePlayer.rotationYaw;
                                                                                          float var224 = var223 * (float) Math.PI;
                                                                                          float var225 = var224 / 180.0F;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 280247352) {
                                                                                             break label1123;
                                                                                          }

                                                                                          var258 = 2000253338 ^ var258;
                                                                                          float var226 = MathHelper.cos(var225);
                                                                                          float var233 = var10;
                                                                                          float var227 = var226 * var233;
                                                                                          double var229 = var227 * 0.5F;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1451249429) {
                                                                                             break label1128;
                                                                                          }

                                                                                          var258 = 1074160566 ^ var258;
                                                                                          var0.addVelocity(var173, 0.1, var229);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1454592679) {
                                                                                             break label1110;
                                                                                          }

                                                                                          var258 = 1110961428 ^ var258;
                                                                                          C342 var96 = C359.INSTANCE.getModuleCollection();
                                                                                          C404 var20 = var96.getModule(C404.class);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1191983621) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1191983621) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                   != (1621414325 ^ var258)
                                                                                             );

                                                                                             int var294 = 2010814422 ^ var258;
                                                                                             throw new IOException("double");
                                                                                          }

                                                                                          var258 = 1199866099 ^ var258;
                                                                                          if (var20 != null) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -2066234783) {
                                                                                                break label1118;
                                                                                             }

                                                                                             var258 ^= 1810048860;
                                                                                             if (var20.isEnabled() != (1534713616 ^ var258)) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -607192958) {
                                                                                                   break label1118;
                                                                                                }

                                                                                                var258 = 1752884297 ^ var258;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1743136055) {
                                                                                                   break label1129;
                                                                                                }

                                                                                                var258 = m2196(var258, 1394819202);

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var258) != 171872216) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new IOException();
                                                                                                } catch (IOException var240) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var258)) {
                                                                                                      case 17030875:
                                                                                                         var258 = 804321109 ^ var258;
                                                                                                         break;
                                                                                                      case 1833766025:
                                                                                                         var258 = 1652108575 ^ var258;
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IOException("Error in hash");
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 2122605682) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                               != 2122605682
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                            != (1711704859 ^ var258)
                                                                                                      );

                                                                                                      int var290 = 1412916078 ^ var258;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }

                                                                                                   var258 = 465120503 ^ var258;
                                                                                                   break label1052;
                                                                                                }
                                                                                             }

                                                                                             var258 = 256304206 ^ var258;
                                                                                          } else {
                                                                                             var258 = m2196(var258, 1688584978);
                                                                                          }

                                                                                          EntityPlayerSP var141 = f2183.thePlayer;
                                                                                          double var197 = var141.motionX;
                                                                                          double var199 = var197 * 0.6;
                                                                                          var141.motionX = var199;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1577461006) {
                                                                                             break label1119;
                                                                                          }

                                                                                          var258 = 1525992651 ^ var258;
                                                                                          EntityPlayerSP var143 = f2183.thePlayer;
                                                                                          double var201 = var143.motionZ;
                                                                                          double var203 = var201 * 0.6;
                                                                                          var143.motionZ = var203;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1985985704) {
                                                                                             break label1112;
                                                                                          }

                                                                                          var258 = 478853021 ^ var258;
                                                                                          EntityPlayerSP var145 = f2183.thePlayer;
                                                                                          byte var205 = (byte)(306266120 ^ var258);
                                                                                          var145.setSprinting((boolean)var205);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1844838336) {
                                                                                             break label1058;
                                                                                          }

                                                                                          var258 = 1177084017 ^ var258;
                                                                                       } else {
                                                                                          var258 = 1686196329 ^ var258;
                                                                                       }

                                                                                       if (var0 instanceof EntityPlayerMP != (1416208505 ^ var258)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1555233846) {
                                                                                             break label1126;
                                                                                          }

                                                                                          var258 = 1885647082 ^ var258;
                                                                                          if (var0.velocityChanged != (604835987 ^ var258)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 543720601) {
                                                                                                break label1117;
                                                                                             }

                                                                                             var258 = 1451548241 ^ var258;
                                                                                             NetHandlerPlayServer var108 = ((EntityPlayerMP)var0).playerNetServerHandler;
                                                                                             S12PacketEntityVelocity var176 = new S12PacketEntityVelocity(var0);
                                                                                             var108.sendPacket(var176);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1806797293) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1806797293
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                      != (1072662316 ^ var258)
                                                                                                );

                                                                                                int var300 = 1665930782 ^ var258;
                                                                                                throw new IllegalAccessException("double");
                                                                                             }

                                                                                             var258 = 2024136576 ^ var258;
                                                                                             byte var177 = (byte)(170660162 ^ var258);
                                                                                             var0.velocityChanged = (boolean)var177;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1365281296) {
                                                                                                break label1113;
                                                                                             }

                                                                                             var258 = 585688051 ^ var258;
                                                                                             var0.motionX = var14;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1176999305) {
                                                                                                break label1125;
                                                                                             }

                                                                                             var258 = 1409026718 ^ var258;
                                                                                             var0.motionY = var16;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -641220229) {
                                                                                                break label1127;
                                                                                             }

                                                                                             var258 = 1340553073 ^ var258;
                                                                                             var0.motionZ = var18;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1493271823) {
                                                                                                break label1109;
                                                                                             }

                                                                                             var258 = 520409598 ^ var258;
                                                                                          } else {
                                                                                             label1040:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var258)) {
                                                                                                   case 98137105:
                                                                                                      var258 ^= 265686579;
                                                                                                      break label1040;
                                                                                                   case 560517365:
                                                                                                      break;
                                                                                                   case 766538106:
                                                                                                      break label1040;
                                                                                                   case 1315443512:
                                                                                                   default:
                                                                                                      break label1118;
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       } else {
                                                                                          var258 = 2142420697 ^ var258;
                                                                                       }

                                                                                       if (var63 != (735780512 ^ var258)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1591276801) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1591276801) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                   != (1980381369 ^ var258)
                                                                                             );

                                                                                             int var303 = 953482830 ^ var258;
                                                                                             throw new RuntimeException("double");
                                                                                          }

                                                                                          var258 = 109748287 ^ var258;
                                                                                          EntityPlayerSP var115 = f2183.thePlayer;
                                                                                          var115.onCriticalHit(var0);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1787688185) {
                                                                                             break label1220;
                                                                                          }

                                                                                          var258 = 1304181240 ^ var258;
                                                                                       } else {
                                                                                          label1032:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var258)) {
                                                                                                case 83402893:
                                                                                                   var258 ^= 1261869511;
                                                                                                   break label1032;
                                                                                                case 329511500:
                                                                                                default:
                                                                                                   break label1117;
                                                                                                case 1428619163:
                                                                                                   break;
                                                                                                case 1915588932:
                                                                                                   break label1032;
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       float var377;
                                                                                       if (((var377 = var9 - 0.0F) == 0.0F ? 0 : (var377 < 0.0F ? -1 : 1))
                                                                                          > (1626179431 ^ var258)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 124533563) {
                                                                                             break label1120;
                                                                                          }

                                                                                          var258 = 1608913565 ^ var258;
                                                                                          EntityPlayerSP var119 = f2183.thePlayer;
                                                                                          var119.onEnchantmentCritical(var0);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -128143407) {
                                                                                             break label1058;
                                                                                          }

                                                                                          var258 = 1404091566 ^ var258;
                                                                                       } else {
                                                                                          var258 = 207007283 ^ var258;
                                                                                       }

                                                                                       float var378;
                                                                                       if (((var378 = var235 - 18.0F) == 0.0F ? 0 : (var378 < 0.0F ? -1 : 1))
                                                                                          >= (1824205140 ^ var258)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1708739235) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1708739235) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                   != (1714485883 ^ var258)
                                                                                             );

                                                                                             int var315 = 1305264451 ^ var258;
                                                                                             throw new RuntimeException("double");
                                                                                          }

                                                                                          var258 = 703279600 ^ var258;
                                                                                          EntityPlayerSP var123 = f2183.thePlayer;
                                                                                          Achievement var188 = AchievementList.overkill;
                                                                                          var123.triggerAchievement(var188);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 713082146) {
                                                                                             break label1110;
                                                                                          }

                                                                                          var258 = 1947396485 ^ var258;
                                                                                       } else {
                                                                                          var258 = 1576654965 ^ var258;
                                                                                       }

                                                                                       EntityPlayerSP var125 = f2183.thePlayer;
                                                                                       var125.setLastAttacker(var0);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1978169079) {
                                                                                          break label1118;
                                                                                       }

                                                                                       var258 = 506826637 ^ var258;
                                                                                       if (var0 instanceof EntityLivingBase != (796360364 ^ var258)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 2075915617) {
                                                                                             while (true) {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 2075915617) {
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                   == (1802505499 ^ var258)) {
                                                                                                   int var318 = 412703868 ^ var258;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 17030875
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                         == (103543333 ^ var258)) {
                                                                                                      var318 = 909770086 ^ var258;
                                                                                                      throw new IOException("double");
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          var258 = 2096948544 ^ var258;
                                                                                          EntityLivingBase var129 = (EntityLivingBase)var0;
                                                                                          EntityPlayerSP var191 = f2183.thePlayer;
                                                                                          EnchantmentHelper.applyThornEnchantments(var129, var191);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1671635102) {
                                                                                             break label1125;
                                                                                          }

                                                                                          var258 = 1013280323 ^ var258;
                                                                                       } else {
                                                                                          var258 = 1083804419 ^ var258;
                                                                                       }

                                                                                       EntityPlayerSP var131 = f2183.thePlayer;
                                                                                       EnchantmentHelper.applyArthropodEnchantments(var131, var0);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 2138549627) {
                                                                                          break label1119;
                                                                                       }

                                                                                       var258 = 704405410 ^ var258;
                                                                                       if (var0 instanceof EntityLivingBase != (1175628301 ^ var258)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 815091818) {
                                                                                             break label1115;
                                                                                          }

                                                                                          var258 = 1633710824 ^ var258;
                                                                                          EntityPlayerSP var135 = f2183.thePlayer;
                                                                                          StatBase var193 = StatList.damageDealtStat;
                                                                                          int var214 = Math.round(var235 * 10.0F);
                                                                                          var135.addStat(var193, var214);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 999737129) {
                                                                                             break label1222;
                                                                                          }

                                                                                          var258 = 1895136649 ^ var258;
                                                                                          if (var13 > (1468507500 ^ var258)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1136841886) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1136841886
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                      != (215422648 ^ var258)
                                                                                                );

                                                                                                int var325 = 1781486041 ^ var258;
                                                                                                throw new IOException("double");
                                                                                             }

                                                                                             var258 = 1187525670 ^ var258;
                                                                                             byte var215 = (byte)(290427214 ^ var258);
                                                                                             int var195 = var13 * var215;
                                                                                             var0.setFire(var195);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1971549616) {
                                                                                                break label1220;
                                                                                             }

                                                                                             var258 = 1953020129 ^ var258;
                                                                                          } else {
                                                                                             label918:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var258)) {
                                                                                                   case 160859910:
                                                                                                      var258 ^= 849382599;
                                                                                                      break label918;
                                                                                                   case 187131953:
                                                                                                   default:
                                                                                                      break label1123;
                                                                                                   case 1082426164:
                                                                                                      break;
                                                                                                   case 1407450356:
                                                                                                      break label918;
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       } else {
                                                                                          var258 = 590709670 ^ var258;
                                                                                       }

                                                                                       EntityPlayerSP var139 = f2183.thePlayer;
                                                                                       var139.addExhaustion(0.3F);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 691621211) {
                                                                                          break label1120;
                                                                                       }

                                                                                       var258 = 1265805783 ^ var258;

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var258) != 163940005) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IOException();
                                                                                       } catch (IOException var239) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var258)) {
                                                                                             case 1923875809:
                                                                                                var258 = 847230854 ^ var258;
                                                                                                break;
                                                                                             case 1955266619:
                                                                                                var258 = m2196(var258, 1924880381);
                                                                                                break;
                                                                                             default:
                                                                                                throw new RuntimeException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -514736176) {
                                                                                          int var333 = 1019025434 ^ var258;
                                                                                          return;
                                                                                       }
                                                                                       break label1109;
                                                                                    }

                                                                                    var258 = 2052456192 ^ var258;
                                                                                    if (var12 == (1161222673 ^ var258)) {
                                                                                       m2196(var258, 1705113073);
                                                                                       return;
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 699846794) {
                                                                                       break label1115;
                                                                                    }

                                                                                    var258 = 1945927196 ^ var258;
                                                                                    var0.extinguish();
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1235935127) {
                                                                                       int var289 = 375229421 ^ var258;
                                                                                       return;
                                                                                    }
                                                                                    break label1114;
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -128143407) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1271329038 ^ var258)) {
                                                                           int var306 = 63218941 ^ var258;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1849068646
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1075610323 ^ var258)) {
                                                                              var306 = 1364267068 ^ var258;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1844838336
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (249677683 ^ var258)) {
                                                                                 var306 = 121165235 ^ var258;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 310455144
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1449191421 ^ var258)) {
                                                                                    var306 = 1212806288 ^ var258;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 967486272
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (151506305 ^ var258)) {
                                                                                       var306 = 660186196 ^ var258;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1485135037
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1911433899 ^ var258)
                                                                                          )
                                                                                        {
                                                                                          var306 = 1169785461 ^ var258;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 194441666
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                == (176837078 ^ var258)) {
                                                                                             var306 = 529314931 ^ var258;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1130183242
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                   == (1782914316 ^ var258)) {
                                                                                                var306 = 1249388815 ^ var258;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1833766025
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258)
                                                                                                      == (1557380984 ^ var258)) {
                                                                                                   var306 = 415465110 ^ var258;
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
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 665018944) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (973855516 ^ var258)) {
                                                                        int var364 = 1859625823 ^ var258;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1053236841
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1568484503 ^ var258)) {
                                                                           var364 = 87557068 ^ var258;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1493271823
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1872961887 ^ var258)) {
                                                                              var364 = 96739746 ^ var258;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1084392983
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1817074472 ^ var258)) {
                                                                                 var364 = 6117990 ^ var258;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 554481930
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (127708159 ^ var258)) {
                                                                                    var364 = 398971539 ^ var258;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -514736176
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1045047479 ^ var258)) {
                                                                                       var364 = 380303244 ^ var258;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 713082146) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1963204059 ^ var258)) {
                                                                     int var360 = 706484767 ^ var258;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1454592679
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (2045056595 ^ var258)) {
                                                                        var360 = 146916317 ^ var258;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 291488841
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (717397373 ^ var258)) {
                                                                           var360 = 1157154592 ^ var258;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1832610208
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (564063324 ^ var258)) {
                                                                              var360 = 473981405 ^ var258;
                                                                              throw new IllegalAccessException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1623527198) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (981373108 ^ var258)) {
                                                                  int var358 = 1412975449 ^ var258;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1690143495
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1570372022 ^ var258)) {
                                                                     var358 = 388795430 ^ var258;
                                                                     throw new RuntimeException("double");
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1985985704) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (579872050 ^ var258)) {
                                                               int var356 = 1020404976 ^ var258;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1791013889
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (70551875 ^ var258)) {
                                                                  var356 = 2010092682 ^ var258;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1784299810) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1823593708 ^ var258)) {
                                                            int var353 = 1046770544 ^ var258;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1311388879
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1447762682 ^ var258)) {
                                                               var353 = 365739572 ^ var258;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1365281296
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (617705818 ^ var258)) {
                                                                  var353 = 2126766050 ^ var258;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 798159121) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1525778285 ^ var258)) {
                                                         int var347 = 1226711861 ^ var258;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -427371631
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (423278881 ^ var258)) {
                                                            var347 = 567531337 ^ var258;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 2072577192
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (62921688 ^ var258)) {
                                                               var347 = 1021684761 ^ var258;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1235935127
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (2118582649 ^ var258)) {
                                                                  var347 = 1292089773 ^ var258;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1058407529
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (2051245705 ^ var258)) {
                                                                     var347 = 1606574472 ^ var258;
                                                                     throw new IOException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 699846794) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1812030262 ^ var258)) {
                                                      int var330 = 513191029 ^ var258;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 815091818
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (2132612024 ^ var258)) {
                                                         var330 = 372729390 ^ var258;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1170121369
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (854214953 ^ var258)) {
                                                            var330 = 993875462 ^ var258;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -82237303) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1007514609 ^ var258)) {
                                                   int var344 = 869158916 ^ var258;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 14828720
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1119635065 ^ var258)) {
                                                      var344 = 1514915922 ^ var258;
                                                      throw new IllegalAccessException("double");
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 543720601) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (942611776 ^ var258)) {
                                                int var304 = 1570063016 ^ var258;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1332786469
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (548450639 ^ var258)) {
                                                   var304 = 1552726788 ^ var258;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -607192958) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (2000821304 ^ var258)) {
                                             int var340 = 367465164 ^ var258;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -2066234783
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (161042533 ^ var258)) {
                                                var340 = 125084613 ^ var258;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1978169079
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1365852484 ^ var258)) {
                                                   var340 = 119374396 ^ var258;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1733397546
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (434343348 ^ var258)) {
                                                      var340 = 878136796 ^ var258;
                                                      throw new IllegalAccessException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1577461006) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (202968003 ^ var258)) {
                                          int var338 = 342226875 ^ var258;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 2138549627
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1680235040 ^ var258)) {
                                             var338 = 1301203105 ^ var258;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 691621211) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (131775712 ^ var258)) {
                                       int var334 = 1560460371 ^ var258;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1127332280
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (805524354 ^ var258)) {
                                          var334 = 443481432 ^ var258;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1977801435
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1127174732 ^ var258)) {
                                             var334 = 1528637887 ^ var258;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 124533563
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (55865346 ^ var258)) {
                                                var334 = 1661982662 ^ var258;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -979330304) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1367396299 ^ var258)) {
                                    int var327 = 1313307147 ^ var258;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -796487757
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1209896007 ^ var258)) {
                                       var327 = 1734174167 ^ var258;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 999737129
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1655288761 ^ var258)) {
                                          var327 = 756574968 ^ var258;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 280247352) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != (888563836 ^ var258));

                           int var326 = 251084719 ^ var258;
                           throw new IOException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 1787688185) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (2108202762 ^ var258)) {
                              int var320 = 277577417 ^ var258;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1263313119
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1946874391 ^ var258)) {
                                 var320 = 937606223 ^ var258;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1639297625
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (810687404 ^ var258)) {
                                    var320 = 1176579934 ^ var258;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 79265537
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1492354488 ^ var258)) {
                                       var320 = 641377433 ^ var258;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1971549616
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1500148442 ^ var258)) {
                                          var320 = 1823892785 ^ var258;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1671635102) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1264088463 ^ var258)) {
                           int var316 = 2105838410 ^ var258;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1176999305 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1437829536 ^ var258)) {
                              var316 = 1015479227 ^ var258;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -901430247) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1040802796 ^ var258)) {
                        int var301 = 606604022 ^ var258;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1555233846 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1984103868 ^ var258)) {
                           var301 = 1805125209 ^ var258;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -641220229) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1580033896 ^ var258)) {
                     int var298 = 667096273 ^ var258;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 78242409 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (226852922 ^ var258)) {
                        var298 = 1070964947 ^ var258;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -1451249429) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1313767483 ^ var258)) {
                  int var295 = 66848271 ^ var258;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1417171239 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1369324868 ^ var258)) {
                     var295 = 1940339945 ^ var258;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != 527059312) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1114638088 ^ var258)) {
               int var291 = 546860825 ^ var258;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -1743136055 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (396513957 ^ var258)) {
                  var291 = 2116478766 ^ var258;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == 1905936393 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (682474136 ^ var258)) {
                     var291 = 718651127 ^ var258;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) != -449874840) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1293317093 ^ var258)) {
            int var286 = 46208602 ^ var258;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == -2033596728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var258) == (1987272961 ^ var258)) {
               var286 = 529827853 ^ var258;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public static boolean isOnLiquid() {
      int var55 = 889857237;
      AxisAlignedBB var15 = f2183.thePlayer.getEntityBoundingBox();
      AxisAlignedBB var9 = var15.offset(0.0, -0.01, 0.0);
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1471076695) {
         label225: {
            label245: {
               var55 = 1357232286;
               int var10 = (int)var9.minY;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -2027043598) {
                  var55 = 813867281;
                  int var11 = MathHelper.floor_double(var9.minX);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -2078996343) {
                     var55 = 2142513764;

                     label222:
                     while (true) {
                        int var42 = MathHelper.floor_double(var9.maxX);
                        byte var3 = (byte)(2142513765 ^ var55);
                        int var43 = var42 + var3;
                        if (var11 >= var43) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                 case 124611989:
                                    var55 ^= 1635078563;
                                 case 557811514:
                                    return (boolean)((byte)(515996615 ^ var55));
                                 case 849730869:
                                 default:
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1521845233) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (244434166 ^ var55)) {
                                          int var82 = 344757900 ^ var55;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -166994376
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (193409274 ^ var55)) {
                                             var82 = 17948741 ^ var55;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 case 2090207941:
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -39759069) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -39759069) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (358011720 ^ var55)) {
                                 int var80 = 326709572 ^ var55;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1022317215 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (103483270 ^ var55)
                                    )
                                  {
                                    var80 = 1885505619 ^ var55;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        var55 = 81239557 ^ var55;
                        int var12 = MathHelper.floor_double(var9.minZ);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -618814709) {
                           break label245;
                        }

                        var55 = 1882453108 ^ var55;

                        while (true) {
                           int var47 = MathHelper.floor_double(var9.maxZ);
                           byte var50 = (byte)(189808660 ^ var55);
                           int var48 = var47 + var50;
                           if (var12 >= var48) {
                              var55 = 1575583127 ^ var55;
                              var11 += 1454980483 ^ var55;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1245058030) {
                                 break label225;
                              }

                              var55 = m2196(var55, 1830546051);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55) != 59489075) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var56) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var55)) {
                                    case -585713655:
                                       var55 = 920710758 ^ var55;
                                       break;
                                    case -145703101:
                                       var55 = 1940401807 ^ var55;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1779551032) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -145703101) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (529010763 ^ var55)) {
                                          int var74 = 951961925 ^ var55;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1779551032
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (841786612 ^ var55)) {
                                             var74 = 215119916 ^ var55;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 var55 = 1928729347 ^ var55;
                                 break;
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1518469288) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -585713655) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1634877501 ^ var55)) {
                                    int var72 = 564170601 ^ var55;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1518469288
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1726594161 ^ var55)) {
                                       var72 = 1951284863 ^ var55;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           var55 = 793037885 ^ var55;
                           WorldClient var33 = f2183.theWorld;
                           BlockPos var49 = new BlockPos(var11, var10, var12);
                           IBlockState var34 = var33.getBlockState(var49);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 547643713) {
                              break label222;
                           }

                           var55 = 1175825966 ^ var55;
                           Block var13 = var34.getBlock();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 269029427) {
                              break label225;
                           }

                           var55 = 671045787 ^ var55;
                           if (var13 instanceof BlockLiquid != (1174305437 ^ var55)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 804508906) {
                                 var55 = 2107404081 ^ var55;
                                 return (boolean)((byte)(945952173 ^ var55));
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 804508906) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (1312023244 ^ var55));

                              int var10000 = 1603416833 ^ var55;
                              throw new IOException("double");
                           }

                           var55 = 1188391445 ^ var55;
                           var12 += 53153929 ^ var55;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 425231424) {
                              break label222;
                           }

                           var55 = 679321846 ^ var55;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55) != 66576034) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var57) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var55)) {
                                 case 225424776:
                                    var55 = 346772309 ^ var55;
                                    break;
                                 case 1521845233:
                                    var55 = 1045435802 ^ var55;
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1472909536) {
                                 break label245;
                              }

                              var55 = 509011441 ^ var55;
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 547643713) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1689617017 ^ var55)) {
                     int var68 = 688623611 ^ var55;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 425231424 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1847743573 ^ var55)) {
                        var68 = 1688945303 ^ var55;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -2078996343 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (785134489 ^ var55)) {
                           var68 = 596579129 ^ var55;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -2027043598 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (201396121 ^ var55)) {
                              var68 = 1748339431 ^ var55;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -618814709) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (243100446 ^ var55)) {
                  int var78 = 1513855732 ^ var55;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1472909536 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (905320169 ^ var55)) {
                     var78 = 2127611412 ^ var55;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1245058030) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (81277933 ^ var55)) {
               int var76 = 1282822508 ^ var55;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 269029427 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (2036794642 ^ var55)) {
                  var76 = 391725819 ^ var55;
                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1471076695) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 161435143);

         throw new IllegalAccessException("double");
      }
   }

   static {
      f2186[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2186[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f2186[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f2186[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f2186[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f2186[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f2186[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f2186[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f2186[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f2186[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f2186[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2186[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2186[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f2186[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f2186[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f2186[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f2186[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f2186[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f2186[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var6 = 148229387;
      int var3 = new Random(-5905757806410049809L).nextInt();
      f2184 = 2122207719 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1185835096) {
         f2183 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1784529320) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 139709007
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1185835096
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 213314971
         );

         throw new IOException();
      }
   }

   public static String ebcurglbkr(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m2195() {
      return new byte[]{
         126, 121, 46, 119, 5, 8, 127, 61, 28, 90, 60, 122, 120, 68, 41, 107, 126, 73, 110, 62, 6, 41, 23, 49, 20, 28, 41, 12, 124, 95, 117, 72, 54, 62, 43, 83
      };
   }

   private static int m2196(int var0, int var1) {
      return var0 ^ var1;
   }
}
