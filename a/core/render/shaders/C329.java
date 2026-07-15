package a.core.render.shaders;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C329 extends C425 implements C387 {
   private final C5 f1999;
   private static int f2000;
   private transient int f2001;
   private static String f2002 = ByteBuffer.wrap(m2039()).asCharBuffer().toString();
   private static String[] f2003 = new String[13];

   public C329() {
      int var10 = 1998666358;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
            case 114300517:
            case 2142240280:
               this.f2001 = 959269105 ^ f2000;
               C342 var5 = C359.INSTANCE.getModuleCollection();
               C5 var7 = (C5)var5.get(C5.class);
               this.f1999 = var7;
               return;
            case 351829964:
               break;
            case 976882942:
            default:
               throw new IOException();
         }
      }
   }

   @Override
   public void onKeyPressEvent(C319 var1) {
      int var24;
      label149: {
         label134: {
            label143: {
               var24 = 392184116;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1157494368) {
                  var24 = 397492925;
                  Iterator var4 = C359.INSTANCE.getModuleCollection().getModules().iterator();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1115023896) {
                     break label143;
                  }

                  var24 = 2609210;

                  while (true) {
                     if (var4.hasNext() == (2609210 ^ var24)) {
                        m2040(var24, 1819617735);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 20873680) {
                        break label134;
                     }

                     var24 = 1375307133 ^ var24;
                     C72 var5 = (C72)var4.next();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1896699334) {
                        break label149;
                     }

                     var24 ^= 1875421192;
                     int var16 = var5.getKeybind().getCode();
                     int var18 = var1.getKey();
                     if (var16 == var18) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -256382343) {
                           break label149;
                        }

                        var24 = 1598298301 ^ var24;
                        var5.toggle();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 177680275) {
                           break;
                        }

                        var24 = 199937783 ^ var24;
                     } else {
                        var24 = m2040(var24, 1420744266);
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1438734379) {
                        break label143;
                     }

                     label107:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                           case 247773665:
                              var24 ^= 326996766;
                           case 1020303283:
                              break label107;
                           case 1146463711:
                           default:
                              break label134;
                           case 1733921636:
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24) != 200240497) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var22) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var24)) {
                           case -1404632591:
                              var24 = m2040(var24, 1200535877);
                              break;
                           case -835862309:
                              var24 = 197386592 ^ var24;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1875719205) {
                           break;
                        }

                        var24 = 1914800449 ^ var24;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1875719205) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (2144013213 ^ var24)) {
                     int var10000 = 1287414936 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 177680275 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (583020579 ^ var24)) {
                        var10000 = 245719710 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1404632591 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1457036539 ^ var24)) {
                           var10000 = 484009484 ^ var24;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1157494368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1185999845 ^ var24)) {
                              var10000 = 1267001632 ^ var24;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1115023896) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1750628786 ^ var24)) {
                  int var32 = 1638609738 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1438734379 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (268237522 ^ var24)) {
                     var32 = 450533660 ^ var24;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 20873680) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (1773370052 ^ var24));

         int var31 = 1303128761 ^ var24;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1896699334) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (813067820 ^ var24)) {
            int var28 = 1127412587 ^ var24;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -256382343 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1806007852 ^ var24)) {
               var28 = 1880212277 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -835862309 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1003399934 ^ var24)) {
                  var28 = 496726411 ^ var24;
                  throw new IOException();
               }
            }
         }
      }
   }

   @Override
   public void onGameCloseEvent(C170 var1) {
      int var4 = 969666891;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -832599463) {
         var4 = 356086079;
         C123.flushDirty();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1446278664) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1446278664) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (1662159284 ^ var4)) {
            int var10000 = 440449851 ^ var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -832599463 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (215593120 ^ var4)) {
               var10000 = 670151224 ^ var4;
               throw new RuntimeException();
            }
         }
      }
   }

   @Override
   public void onChatReceivedEvent(C236 var1) {
      int var55;
      label196: {
         label195: {
            var55 = 1391587648;
            label194:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1752200702) {
               var55 = 1109975816;
               if (mc.thePlayer == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 289871938) {
                     return;
                  }
                  break label195;
               }

               var55 = 547701245;
               String var6 = var1.message.getUnformattedText();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 86642665) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 86642665) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 3956218);

                  throw new IOException("double");
               }

               var55 = 1753782401;
               String var7 = StringUtils.stripControlCodes(var6);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1145357323) {
                  break label195;
               }

               var55 = 45803162;
               String var8 = var1.message.toString();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 366425296) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 366425296) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1683280899);

                  throw new IOException("double");
               }

               var55 = 1239382624;
               String var3 = ghyxowvpyc(m2035(), var55);
               if (!var7.contains(var3)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1325126402) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1866033507) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1771408997
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1325126402
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 902930485
                     );

                     throw new IOException("double");
                  }

                  var55 = 1578445275;
                  Stream var21 = Arrays.stream(C370.KILL_TRIGGERS);
                  String var45 = mc.thePlayer.getName();
                  String var5 = ghyxowvpyc(m2034(), var55);
                  String var36 = var7.replace(var45, var5);
                  Predicate var37 = var36::contains;
                  if (var21.anyMatch(var37)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -257339686) {
                        var55 = 1450484825;
                        int var23 = C370.killCount;
                        byte var38 = 1;
                        C370.killCount = var23 + var38;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1281023286) {
                           var55 = m2040(var55, 1450134775);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55) != 1714744) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var50) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var55)) {
                                 case -1433188781:
                                    var55 = m2040(var55, 1481482284);
                                    break;
                                 case 14632304:
                                    var55 = 755245128 ^ var55;
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1761494833) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1761494833) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (1365189346 ^ var55));

                                 int var10000 = 1697938917 ^ var55;
                                 throw new IllegalAccessException("double");
                              }

                              m2040(var55, 1090053578);
                              return;
                           }
                        }
                     }
                     break label195;
                  }

                  var55 = 2143352424;
               } else {
                  var55 = 2143352424;
               }

               String var39 = ghyxowvpyc(m2037(), var55);
               if (var8.contains(var39) == (2143352424 ^ var55)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -33049789) {
                     break label196;
                  }

                  var55 = 2059325234 ^ var55;
                  String var40 = ghyxowvpyc(m2036(), var55);
                  if (var8.contains(var40) == (92158298 ^ var55)) {
                     m2040(var55, 1754862710);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 737266384) {
                     break label194;
                  }

                  var55 = 2089374796 ^ var55;
               } else {
                  var55 = m2040(var55, 104307582);
               }

               int var29 = C370.gamesPlayed;
               byte var41 = (byte)(2046258455 ^ var55);
               C370.gamesPlayed = var29 + var41;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -809801549) {
                  break label195;
               }

               var55 = 129698014 ^ var55;
               String var42 = ghyxowvpyc(m2038(), var55);
               if (var8.contains(var42) == (2118936008 ^ var55)) {
                  int var65 = 329992420 ^ var55;
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -228381117) {
                  break label196;
               }

               var55 = 102153297 ^ var55;
               int var33 = C370.deathCount;
               byte var43 = (byte)(2019219864 ^ var55);
               C370.deathCount = var33 + var43;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1026110261) {
                  int var61 = 364770485 ^ var55;
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1026110261) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (195912416 ^ var55)) {
                  int var58 = 1015108037 ^ var55;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1752200702 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1957983019 ^ var55)) {
                     var58 = 1579756705 ^ var55;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 737266384 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1445866744 ^ var55)) {
                        var58 = 1689503136 ^ var55;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1281023286) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1279298481 ^ var55)) {
               int var66 = 2024974272 ^ var55;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -809801549 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (886497229 ^ var55)) {
                  var66 = 170218958 ^ var55;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 289871938 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1980209887 ^ var55)) {
                     var66 = 947246117 ^ var55;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 14632304 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1546968708 ^ var55)) {
                        var66 = 1065911058 ^ var55;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -257339686 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (416286261 ^ var55)) {
                           var66 = 506016638 ^ var55;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1145357323 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (771749136 ^ var55)) {
                              var66 = 601506723 ^ var55;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -228381117) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (146575581 ^ var55)) {
            int var62 = 972965032 ^ var55;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -33049789 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (287549880 ^ var55)) {
               var62 = 1447070554 ^ var55;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1433188781 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1439200174 ^ var55)) {
                  var62 = 1621099447 ^ var55;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var34;
      label242: {
         label241: {
            label265: {
               label239: {
                  label251: {
                     var34 = 160873944;
                     label211:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1286991552) {
                        label235: {
                           var34 = 235688821;
                           long var2 = C370.endTime;
                           if (var2 == -1L) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1885510568) {
                                 break label211;
                              }

                              var34 = 106228241;
                              if (!mc.isSingleplayer()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 849825928) {
                                    break label242;
                                 }

                                 var34 = 1344909157;
                                 if (mc.getCurrentServerData() == null) {
                                    var34 = 1534326149;
                                    break label235;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -2125628630) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -2125628630) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1682755519);

                                    throw new IllegalAccessException("double");
                                 }

                                 var34 = 1285163866;
                              } else {
                                 var34 = 1285163866;
                              }

                              if (mc.currentScreen instanceof C57 != (1285163866 ^ var34)) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                                       case 23641244:
                                          break;
                                       case 74070372:
                                          var34 ^= 401211103;
                                       case 631334182:
                                          break label235;
                                       case 785761004:
                                       default:
                                          break label265;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1691376338) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1691376338) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (1532087671 ^ var34));

                                 int var40 = 1623085541 ^ var34;
                                 throw new RuntimeException("double");
                              }

                              var34 ^= 803130718;
                              if (mc.currentScreen instanceof GuiMultiplayer != (1665451524 ^ var34)) {
                                 var34 ^= 943141761;
                                 break label235;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 438710307) {
                                 break label241;
                              }

                              var34 = 958851895 ^ var34;
                              if (mc.currentScreen instanceof GuiDisconnected != (1516383539 ^ var34)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -753833574) {
                                    break label242;
                                 }

                                 var34 = 17946806 ^ var34;
                                 break label235;
                              }

                              var34 = m2040(var34, 1392911903);
                           } else {
                              var34 = m2040(var34, 124278873);
                           }

                           long var22 = C370.endTime;
                           long var52;
                           if (((var52 = var22 - -1L) == 0L ? 0 : (var52 < 0L ? -1 : 1)) != (157551404 ^ var34)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1260411232) {
                                 break label241;
                              }

                              var34 ^= 1306681097;
                              if (mc.isSingleplayer() == (1149654053 ^ var34)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 607297834) {
                                    break label265;
                                 }

                                 var34 ^= 7934282;
                                 if (mc.getCurrentServerData() == null) {
                                    var34 ^= 1581798304;
                                    break label251;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 670706554) {
                                    break label241;
                                 }

                                 var34 ^= 1454245142;
                              } else {
                                 label193:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                                       case 79955841:
                                          var34 ^= 1456936028;
                                       case 1302610190:
                                          break label193;
                                       case 1680206697:
                                       default:
                                          break label241;
                                       case 1988481869:
                                    }
                                 }
                              }

                              C370.reset();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1836448824) {
                                 break label239;
                              }

                              var34 ^= 149313206;
                              break label251;
                           } else {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                                    case 36822209:
                                       var34 ^= 332602851;
                                       break label251;
                                    case 1580548651:
                                    default:
                                       break label239;
                                    case 1897957576:
                                       break;
                                    case 1972844846:
                                       break label251;
                                 }
                              }
                           }
                        }

                        C370.endTime = System.currentTimeMillis();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -610292694) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -610292694) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (1535516489 ^ var34));

                           int var41 = 477845506 ^ var34;
                           throw new RuntimeException("double");
                        }

                        var34 = 232185037 ^ var34;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 132098398) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var33) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                              case -1256170694:
                                 var34 = 24359387 ^ var34;
                                 break;
                              case -1255585214:
                                 var34 = 24286196 ^ var34;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1094855198) {
                           break label265;
                        }

                        var34 = m2040(var34, 1298181235);
                        break label251;
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1885510568) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1940914424 ^ var34)) {
                           int var42 = 2045404880 ^ var34;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1286991552 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (202393461 ^ var34)) {
                              var42 = 1702829988 ^ var34;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  C123.tick();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -709314952) {
                     int var51 = 1391822645 ^ var34;
                     return;
                  }
                  break label265;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1836448824) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (2002111220 ^ var34));

               int var47 = 1578560754 ^ var34;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 607297834) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (649211393 ^ var34)) {
                  int var48 = 600303535 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -709314952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1407974226 ^ var34)) {
                     var48 = 888199170 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1094855198 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (6914425 ^ var34)) {
                        var48 = 461554942 ^ var34;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1260411232) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1448188158 ^ var34)) {
               int var44 = 1214658010 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 438710307 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1078466166 ^ var34)) {
                  var44 = 1047540213 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 670706554 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1013519996 ^ var34)) {
                     var44 = 1004374406 ^ var34;
                     throw new IOException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -753833574) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1285548079 ^ var34)) {
            int var10000 = 529140993 ^ var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 849825928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1516200705 ^ var34)) {
               var10000 = 332216326 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1256170694 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1396274393 ^ var34)) {
                  var10000 = 1759998496 ^ var34;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   @Override
   public void onShaderEvent(C212 var1) {
      int var8 = 2039166111;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -866540293) {
         var8 = 942141808;
         if (mc.thePlayer != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1052800127) {
               var8 = 1265126381;
               this.f1999.renderCounterBlur();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1531076458) {
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1531076458) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (243377997 ^ var8)) {
                  int var10000 = 1074658348 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1578007722 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (503961283 ^ var8)) {
                     var10000 = 1013240239 ^ var8;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1052800127 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1947963392 ^ var8)) {
                        var10000 = 788247342 ^ var8;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         } else {
            m2040(var8, 1944469221);
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -866540293) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 781296048);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      int var8 = 709810769;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1383518857) {
         var8 = 689606390;
         if (mc.thePlayer != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1221883825) {
               var8 = 651693956;
               this.f1999.renderCounter();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 918584353) {
                  return;
               }
            }
         } else {
            label40:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
                  case 262364646:
                  case 972609743:
                     return;
                  case 436855339:
                  default:
                     break label40;
                  case 798485283:
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 918584353) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (824044325 ^ var8)) {
            int var10000 = 503302045 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1221883825 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (971699401 ^ var8)) {
               var10000 = 447686399 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1383518857 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (238830879 ^ var8)) {
                  var10000 = 1165540107 ^ var8;
                  throw new IOException();
               }
            }
         }
      }
   }

   @Override
   public void onWorldEvent(C102 var1) {
      int var15 = 1915474742;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1856071245) {
         var15 = 617428419;
         if (!(var1 instanceof C102.Load)) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 644460057) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 644460057) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1055252975);

            throw new IOException("double");
         }

         var15 = 1601671111;
         C95.hiddenBlocks.clear();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -71532998) {
            var15 = 73920102;
            KeyBinding var8 = mc.gameSettings.keyBindSprint;
            boolean var3 = false;
            var8.pressed = var3;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 591360816) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 591360816) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 325600416
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 523172809
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 710423310
               );

               throw new RuntimeException("double");
            }

            var15 = 178748631;
            KeyBinding var11 = mc.gameSettings.keyBindSneak;
            boolean var12 = false;
            var11.pressed = var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1429989048) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1429989048) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 897500817);

               throw new IOException("double");
            }

            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -71532998) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1419430179 ^ var15)) {
            int var10000 = 1904633672 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1856071245 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (729050733 ^ var15)) {
               var10000 = 605843053 ^ var15;
               throw new RuntimeException();
            }
         }
      }
   }

   static {
      f2003[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2003[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f2003[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f2003[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f2003[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f2003[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f2003[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f2003[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f2003[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2003[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f2003[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f2003[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f2003[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(4429079125550274482L).nextInt();
      f2000 = -1659392229 ^ var3;
   }

   public static String ghyxowvpyc(byte[] var0, int var1) {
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
      String var29 = f2002;
      int var84 = var10 + var9;
      String var30 = var29.substring(var10, var84);
      Charset var64 = StandardCharsets.UTF_16BE;
      byte[] var11 = var30.getBytes(var64);
      int var12 = 0;

      while (true) {
         int var66 = var11.length;
         if (var12 >= var66) {
            Charset var89 = StandardCharsets.UTF_16BE;
            return new String(var11, var89);
         }

         byte var86 = var11[var12];
         int var93 = var8.length;
         int var92 = var12 % var93;
         byte var91 = var8[var92];
         byte var88 = (byte)(var86 ^ var91);
         var11[var12] = var88;
         var12++;
      }
   }

   private static byte[] m2034() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 0};
   }

   private static byte[] m2035() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 1};
   }

   private static byte[] m2036() {
      return new byte[]{0, 0, 0, 19, 0, 0, 0, 2};
   }

   private static byte[] m2037() {
      return new byte[]{0, 0, 0, 44, 0, 0, 0, 21};
   }

   private static byte[] m2038() {
      return new byte[]{0, 0, 0, 9, 0, 0, 0, 65};
   }

   private static byte[] m2039() {
      return new byte[]{
         49,
         31,
         49,
         8,
         57,
         101,
         49,
         84,
         56,
         92,
         57,
         76,
         57,
         18,
         49,
         65,
         56,
         93,
         57,
         24,
         57,
         66,
         49,
         89,
         56,
         83,
         57,
         65,
         57,
         18,
         49,
         84,
         56,
         85,
         57,
         89,
         57,
         91,
         49,
         91,
         56,
         13,
         50,
         114,
         52,
         95,
         51,
         92,
         50,
         87,
         50,
         95,
         50,
         116,
         52,
         69,
         51,
         80,
         50,
         90,
         50,
         64,
         50,
         74,
         52,
         82,
         51,
         86,
         50,
         64,
         50,
         93,
         50,
         94,
         52,
         93,
         51,
         8,
         50,
         102,
         50,
         97,
         50,
         127,
         52,
         108,
         51,
         118,
         50,
         123,
         50,
         121,
         50,
         124,
         52,
         114,
         51,
         123,
         50,
         112,
         50,
         24,
         50,
         17,
         52,
         69,
         51,
         84,
         50,
         88,
         50,
         65,
         50,
         84,
         52,
         14,
         51,
         18,
         50,
         27,
         50,
         68,
         50,
         93,
         52,
         82,
         51,
         76,
         50,
         20,
         50,
         104,
         49,
         87,
         57,
         70,
         54,
         16,
         48,
         92,
         50,
         88,
         49,
         93,
         57,
         87,
         54,
         17
      };
   }

   private static int m2040(int var0, int var1) {
      return var0 ^ var1;
   }
}
