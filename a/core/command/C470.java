package a.core.command;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.Stream;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C470 {
   public static String CHAT_PREFIX;
   public List<C256> commands;
   private static int f3034;
   private transient int f3035;
   private static byte[] f3036 = m3202();
   private static String[] f3037 = new String[19];

   public C470() {
      int var6 = 1018892031;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6)) {
            case 95048117:
            case 2088219129:
               var6 = 1437096609;
               this.f3035 = 1675664178 ^ f3034;
               var6 = m3206(var6, 153785560);
               int var10000 = 875697337 ^ var6;
               ArrayList var2 = new ArrayList();
               this.commands = var2;
               return;
            case 253212119:
            default:
               throw new IllegalAccessException();
            case 1537840952:
         }
      }
   }

   public boolean execute(String var1) {
      int var46 = 2018755187;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1029827685) {
         var46 = 368853451;
         String var3 = CHAT_PREFIX;
         if (!var1.startsWith(var3)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1344139688) {
               return false;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1344139688) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 5011692);

               throw new IOException("double");
            }
         } else {
            label218: {
               label253: {
                  label216: {
                     label215: {
                        label214: {
                           label213:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                 case 177777285:
                                    var46 = 1723716287;
                                 case 1939433839:
                                    byte var33 = (byte)(1723716286 ^ var46);
                                    String var11 = var1.substring(var33);
                                    String var34 = buacxwlrep(m3204(), var46);
                                    String[] var6 = var11.split(var34);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 904828411) {
                                       break label214;
                                    }

                                    var46 = 1266512508 ^ var46;
                                    Iterator var7 = this.commands.iterator();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1845823001) {
                                       break label215;
                                    }

                                    var46 = 2008150323 ^ var46;

                                    while (true) {
                                       if (var7.hasNext() != (1517375984 ^ var46)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -745894014) {
                                             break label218;
                                          }

                                          var46 ^= 1046977501;
                                          C256 var8 = (C256)var7.next();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 548819307) {
                                             break label253;
                                          }

                                          var46 = 1026081610 ^ var46;
                                          String var22 = var8.getName();
                                          byte var4 = (byte)(1497237863 ^ var46);
                                          String var36 = var6[var4];
                                          if (var22.equalsIgnoreCase(var36) == (1497237863 ^ var46)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -906998982) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -906998982) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (908809471 ^ var46));

                                                int var58 = 1824893367 ^ var46;
                                                throw new IllegalAccessException("double");
                                             }

                                             var46 = 2051514812 ^ var46;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 466437849) {
                                                break label215;
                                             }

                                             var46 = 443017589 ^ var46;
                                             Stream var26 = Arrays.stream(var8.getOtherPrefixes());
                                             Predicate var38 = var1x -> {
                                                int var9 = 1491333231;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -954236038) {
                                                   byte var4x = 0;
                                                   String var6x = var6[var4x];
                                                   return var1x.equalsIgnoreCase(var6x);
                                                } else {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -954236038) {
                                                      }
                                                   } while (
                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 959121187
                                                         || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -696023951
                                                         || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1621646736
                                                   );

                                                   throw new IOException();
                                                }
                                             };
                                             if (var26.anyMatch(var38) == (958284206 ^ var46)) {
                                                var46 ^= 308652150;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1541361345) {
                                                   break label213;
                                                }

                                                label168:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                                      case 71319145:
                                                         var46 ^= 2045620112;
                                                         break label168;
                                                      case 704862897:
                                                         break;
                                                      case 945693815:
                                                      default:
                                                         break label218;
                                                      case 1287183365:
                                                         break label168;
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 228029) {
                                                      throw null;
                                                   }

                                                   throw new IllegalAccessException();
                                                } catch (IllegalAccessException var47) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                                      case -1800261054:
                                                         var46 = 692416392 ^ var46;
                                                         break;
                                                      case -1315006656:
                                                         var46 = 1843460904 ^ var46;
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -560378365) {
                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 161788369) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (603939056 ^ var46)) {
                                                            int var54 = 28023982 ^ var46;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -560378365
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (88954330 ^ var46)) {
                                                               var54 = 418858708 ^ var46;
                                                               throw new IOException("double");
                                                            }
                                                         }
                                                      }
                                                   }

                                                   var46 = 564295728 ^ var46;
                                                   continue;
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -923660943) {
                                                break label216;
                                             }

                                             var46 ^= 1567913843;
                                          } else {
                                             var46 = 1028931514 ^ var46;
                                          }

                                          byte var42 = (byte)(1684682460 ^ var46);
                                          int var43 = var6.length;
                                          String[] var41 = Arrays.copyOfRange(var6, var42, var43);
                                          var8.execute(var41);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 592557803) {
                                             var46 = 1122590032 ^ var46;
                                             return (boolean)((byte)(646146956 ^ var46));
                                          }
                                          break label214;
                                       }

                                       label180:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                             case 255579312:
                                                var46 ^= 1071809219;
                                                break label180;
                                             case 948761226:
                                                break;
                                             case 996924267:
                                             default:
                                                break label216;
                                             case 1602720030:
                                                break label180;
                                          }
                                       }

                                       C129.print(buacxwlrep(m3205(), var46));
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 748591515) {
                                          var46 = 361732643 ^ var46;
                                          return (boolean)((byte)(1880901904 ^ var46));
                                       }
                                       break label253;
                                    }
                                 case 265043047:
                                 default:
                                    break label213;
                                 case 1869594368:
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1541361345) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (831770762 ^ var46)) {
                                 int var56 = 701010582 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -2132653949
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1882432817 ^ var46)) {
                                    var56 = 774008440 ^ var46;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 592557803) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1803910114 ^ var46)) {
                              int var64 = 74371555 ^ var46;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 904828411 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (262525463 ^ var46)) {
                                 var64 = 1895947520 ^ var46;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 466437849) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1402319646 ^ var46)) {
                           int var62 = 1913523956 ^ var46;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1845823001 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1093070413 ^ var46)) {
                              var62 = 2106286607 ^ var46;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -923660943) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (109093097 ^ var46));

                  int var10000 = 1713230661 ^ var46;
                  throw new RuntimeException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 548819307) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1171588398 ^ var46)) {
                     int var59 = 2026039406 ^ var46;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 748591515 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1215697171 ^ var46)) {
                        var59 = 1876467924 ^ var46;
                        throw new IOException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -745894014) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (119463885 ^ var46));

            int var61 = 140245211 ^ var46;
            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1029827685) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1386965414);

         throw new IOException("double");
      }
   }

   public List<C256> getCommands() {
      int var5 = 1364983776;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1965031678) {
         return this.commands;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1965031678) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1661083160
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 868883002
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1825256779
         );

         throw new IOException();
      }
   }

   public C256 getCommand(Class<? extends C256> var1) {
      int var14 = 751752093;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1719049449) {
         Stream var5 = this.getCommands().stream();
         Predicate var10 = var1x -> {
            int var8 = 688536291;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1213323033) {
               var8 = 1499575779;
               Class var5x = var1x.getClass();
               if (var1 == var5x) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -888295654) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -888295654) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 640470796);

                     throw new RuntimeException("double");
                  } else {
                     var8 = 487052430;
                     byte var18 = 1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -398547856) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -398547856) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1898384094);

                        throw new RuntimeException("double");
                     } else {
                        var8 = 454954822;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8) != 76162697) {
                              throw null;
                           } else {
                              throw new IllegalAccessException();
                           }
                        } catch (IllegalAccessException var9) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var8)) {
                              case -1326110829:
                                 var8 = 1793339101;
                                 break;
                              case -655328720:
                                 var8 = 132416873;
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1059334984) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1059334984) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != (754363008 ^ var8));

                              int var17 = 1773562704 ^ var8;
                              throw new IllegalAccessException("double");
                           } else {
                              m3206(var8, 450173493);
                              return (boolean)var18;
                           }
                        }
                     }
                  }
               } else {
                  label101:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
                        case 221055238:
                           var8 = 1254149167;
                        case 493129889:
                           byte var4 = (byte)(1254149167 ^ var8);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1443258746) {
                              int var16 = 1475433331 ^ var8;
                              return (boolean)var4;
                           }
                           break label101;
                        case 748454418:
                           break;
                        case 1814185185:
                        default:
                           break label101;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1326110829) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1934646632 ^ var8)) {
                        int var10000 = 1524832746 ^ var8;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1443258746 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (768334523 ^ var8)) {
                           var10000 = 2066227448 ^ var8;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -655328720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1475552110 ^ var8)) {
                              var10000 = 2012568015 ^ var8;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1213323033) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1077206237
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -376636704
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 877635844
               );

               throw new RuntimeException("double");
            }
         };
         Optional var7 = var5.filter(var10).findFirst();
         return (C256)var7.orElse(null);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1719049449) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 939861803
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1284967009
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 767080570
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f3037[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3037[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f3037[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f3037[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f3037[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f3037[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f3037[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f3037[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f3037[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f3037[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f3037[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f3037[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f3037[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f3037[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f3037[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f3037[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f3037[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f3037[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f3037[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var6 = 1161739502;
      int var3 = new Random(-6251356529691523166L).nextInt();
      f3034 = 901649936 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 703981426) {
         var6 = 763445999;
         CHAT_PREFIX = buacxwlrep(m3203(), var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 703981426) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 368728502
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1812600697
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1570675462
         );

         throw new RuntimeException();
      }
   }

   public static String buacxwlrep(byte[] var0, int var1) {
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
         byte[] var28 = f3036;
         int var35 = f3036.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m3202() {
      return new byte[]{
         62,
         13,
         55,
         25,
         118,
         103,
         70,
         111,
         3,
         71,
         18,
         61,
         2,
         122,
         68,
         88,
         14,
         110,
         87,
         78,
         73,
         112,
         111,
         3,
         4,
         76,
         36,
         49,
         99,
         8,
         56,
         93,
         87,
         106,
         7,
         36,
         127,
         78,
         39,
         88,
         124,
         93,
         13,
         121,
         88,
         22,
         2,
         65,
         31,
         76,
         4,
         125,
         8,
         122,
         73,
         4,
         23,
         71,
         67,
         8,
         107,
         102,
         115,
         85,
         106,
         121,
         36,
         45,
         7,
         54,
         40,
         52,
         59,
         86,
         42,
         103,
         26,
         80,
         23,
         80,
         118,
         100,
         84
      };
   }

   private static byte[] m3203() {
      return new byte[]{-9, -60, 4, 3};
   }

   private static byte[] m3204() {
      return new byte[]{-15, -59, 5, 10};
   }

   private static byte[] m3205() {
      return new byte[]{
         -15, -59, 7, 100, 71, 49, 112, 47, 52, 19, 35, 102, 50, 39, 117, 4, 56, 120, 96, 24, 120, 40, 95, 90, 53, 25, 18, 102, 84, 83, 9, 14, 103, 112
      };
   }

   private static int m3206(int var0, int var1) {
      return var0 ^ var1;
   }
}
