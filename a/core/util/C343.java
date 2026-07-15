package a.core.util;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelEncoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

@Sharable
public class C343 extends MessageToMessageEncoder<ByteBuf> {
   private final UserConnection f2130;
   private boolean f2131;
   private static int f2132;
   private transient int f2133;
   private static String[] f2134 = new String[17];

   public C343(UserConnection var1) {
      int var7 = 1635244122;
      super();

      label24:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
            case 215503449:
            case 1092455846:
               var7 = 967996510;
               this.f2133 = 1334137985 ^ f2132;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
                     case 264894660:
                        var7 = 399124205;
                        break label24;
                     case 290959209:
                     default:
                        throw new IOException();
                     case 1128599547:
                        break;
                     case 1961011512:
                        break label24;
                  }
               }
            case 1334707285:
               break;
            case 1965650156:
            default:
               throw new IOException();
         }
      }

      var7 = 935453025 ^ var7;
      this.f2130 = var1;
      int var10000 = 395260509 ^ var7;
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   protected void encode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      int var47 = 664600894;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1021839857) {
         var47 = 17042093;
         if (this.f2130.checkOutgoingPacket()) {
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                  case 15977222:
                     var47 = 846604535;
                  case 712345069:
                     label330: {
                        if (this.f2130.shouldTransformPacket() == (846604535 ^ var47)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1817098311) {
                              var47 = 865501950 ^ var47;
                              ByteBuf var37 = var2.retain();
                              var3.add(var37);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 252006472) {
                                 int var76 = 1526393155 ^ var47;
                                 return;
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 252006472) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1589910448 ^ var47));

                              int var75 = 1753169625 ^ var47;
                              throw new IOException("double");
                           }
                        } else {
                           label348: {
                              label349: {
                                 label331: {
                                    var47 = m2154(var47, 1222868499);
                                    ByteBuf var19 = var1.alloc().buffer();
                                    ByteBuf var7 = var19.writeBytes(var2);
                                    label242:
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -727009501) {
                                       var47 ^= 176802009;

                                       label324: {
                                          Throwable var58;
                                          label292: {
                                             label291: {
                                                label290: {
                                                   label289: {
                                                      label288: {
                                                         label325: {
                                                            byte var8;
                                                            try {
                                                               var8 = this.m2144(var1, var7);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -2132479509) {
                                                                  break label331;
                                                               }

                                                               var47 ^= 1557518543;
                                                               UserConnection var24 = this.f2130;
                                                               Function var44 = CancelEncoderException::generate;
                                                               var24.transformOutgoing(var7, var44);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1716139921) {
                                                                  break label349;
                                                               }
                                                            } catch (Throwable var53) {
                                                               var58 = var53;
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                                                  case -2132479509:
                                                                     break label289;
                                                                  case -1151589848:
                                                                     break label325;
                                                                  case -1022781535:
                                                                     break label290;
                                                                  case 683368170:
                                                                     break label291;
                                                                  case 1716139921:
                                                                     break label288;
                                                                  default:
                                                                     throw new IllegalAccessException("Error in hash");
                                                               }
                                                            }

                                                            var47 ^= 1776168239;
                                                            if (var8 != (1159162845 ^ var47)) {
                                                               try {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 683368170) {
                                                                     break label242;
                                                                  }

                                                                  var47 ^= 1383919512;
                                                                  C131.compress(var1, var7);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1151589848) {
                                                                     break label330;
                                                                  }
                                                               } catch (Throwable var52) {
                                                                  var58 = var52;
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                                                     case -2132479509:
                                                                        break label289;
                                                                     case -1151589848:
                                                                        break label325;
                                                                     case -1022781535:
                                                                        break label290;
                                                                     case 683368170:
                                                                        break label291;
                                                                     case 1716139921:
                                                                        break label288;
                                                                     default:
                                                                        throw new IllegalAccessException("Error in hash");
                                                                  }
                                                               }

                                                               var47 ^= 789231281;
                                                            } else {
                                                               label282:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                                                     case 98379243:
                                                                        var47 ^= 2104908073;
                                                                     case 716068308:
                                                                        break label282;
                                                                     case 1631560549:
                                                                        break;
                                                                     case 1915257626:
                                                                     default:
                                                                        break label242;
                                                                  }
                                                               }
                                                            }

                                                            try {
                                                               ByteBuf var43 = var7.retain();
                                                               var3.add(var43);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1022781535) {
                                                                  break label348;
                                                               }
                                                               break label324;
                                                            } catch (Throwable var51) {
                                                               var58 = var51;
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                                                  case -2132479509:
                                                                     break label289;
                                                                  case -1151589848:
                                                                     break;
                                                                  case -1022781535:
                                                                     break label290;
                                                                  case 683368170:
                                                                     break label291;
                                                                  case 1716139921:
                                                                     break label288;
                                                                  default:
                                                                     throw new IllegalAccessException("Error in hash");
                                                               }
                                                            }
                                                         }

                                                         var47 ^= 663981466;
                                                         break label292;
                                                      }

                                                      var47 ^= 472993581;
                                                      break label292;
                                                   }

                                                   var47 ^= 1088722914;
                                                   break label292;
                                                }

                                                var47 ^= 144259883;
                                                break label292;
                                             }

                                             var47 ^= 1978622466;
                                          }

                                          Throwable var9;
                                          while (true) {
                                             try {
                                                var9 = var58;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -2017440007) {
                                                   break label348;
                                                }
                                                break;
                                             } catch (Throwable var50) {
                                                var58 = var50;
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                                   case -2017440007:
                                                      var47 ^= 0;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }
                                          }

                                          var47 ^= 1032700037;
                                          var7.release();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1806584528) {
                                             int var61 = 312449323 ^ var47;
                                             throw var9;
                                          }
                                          break label242;
                                       }

                                       var47 ^= 1028587327;
                                       var7.release();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 696151640) {
                                          var47 ^= 995173390;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -201896407) {
                                             var47 = m2154(var47, 11950679);

                                             label190: {
                                                label189: {
                                                   label188: {
                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 161801506) {
                                                            throw null;
                                                         }
                                                      } catch (RuntimeException var49) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                                            case -1799266910:
                                                               break label189;
                                                            case -163210095:
                                                               break label188;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }

                                                      try {
                                                         throw new RuntimeException();
                                                      } catch (RuntimeException var48) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                                            case -1799266910:
                                                               break label189;
                                                            case -163210095:
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }
                                                   }

                                                   var47 = 1180178652 ^ var47;
                                                   break label190;
                                                }

                                                var47 = m2154(var47, 705200378);
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -997893517) {
                                                label153:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                                      case 154739847:
                                                      default:
                                                         break label153;
                                                      case 160969591:
                                                         int var68 = 653002782 ^ var47;
                                                         return;
                                                      case 1373694950:
                                                         break;
                                                      case 1719198455:
                                                         return;
                                                   }
                                                }
                                             }

                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -997893517) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1031026471 ^ var47));

                                             int var69 = 1846009566 ^ var47;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -201896407) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (580854880 ^ var47)) {
                                          int var62 = 917942572 ^ var47;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1806584528
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (34162784 ^ var47)) {
                                             var62 = 1959536808 ^ var47;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -727009501
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (417833251 ^ var47)) {
                                                var62 = 1145700104 ^ var47;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1799266910
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (456386316 ^ var47)) {
                                                   var62 = 1121531015 ^ var47;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 683368170
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (663146416 ^ var47)) {
                                                      var62 = 1391111394 ^ var47;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 696151640
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2032663645 ^ var47)) {
                                                         var62 = 445020333 ^ var47;
                                                         throw new RuntimeException();
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -2132479509) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (2030494811 ^ var47));

                                 int var71 = 464983171 ^ var47;
                                 throw new IOException("double");
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1716139921) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (134603794 ^ var47));

                              int var70 = 1502595295 ^ var47;
                              throw new IllegalAccessException("double");
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1817098311) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1733245559 ^ var47)) {
                              int var72 = 2058424527 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -2017440007 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (362626062 ^ var47)) {
                                 var72 = 1983498076 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1022781535
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1226771030 ^ var47)) {
                                    var72 = 1016236090 ^ var47;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -203089278) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (927642197 ^ var47)) {
                           int var59 = 1251078386 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1151589848 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (171533400 ^ var47)) {
                              var59 = 1142822511 ^ var47;
                              throw new IOException("double");
                           }
                        }
                     }
                  case 376377733:
                     break;
                  case 1861526382:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 2011028971) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1642086713);

                     throw new IllegalAccessException("double");
               }
            }
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 136336744) {
            throw CancelEncoderException.generate(null);
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 136336744) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (759231044 ^ var47)) {
            int var10000 = 1071380151 ^ var47;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1021839857 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (154319330 ^ var47)) {
               var10000 = 1353800738 ^ var47;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private boolean m2144(ChannelHandlerContext var1, ByteBuf var2) throws InvocationTargetException {
      int var60;
      label161: {
         label177: {
            label167: {
               var60 = 884655466;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1512690863) {
                  var60 = 1819252251;
                  if (this.f2131) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 1669116123) {
                        return false;
                     }
                  } else {
                     label156:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var60)) {
                           case 35151547:
                              var60 = 4040174;
                              break label156;
                           case 360467770:
                           default:
                              break label167;
                           case 1631412991:
                              break;
                           case 1766883911:
                              break label156;
                        }
                     }

                     List var14 = var1.pipeline().names();
                     String var4 = qzvgtxmpcq(m2152(), m2145(), var60);
                     int var7 = var14.indexOf(var4);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 32321392) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 32321392) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != (1590815952 ^ var60));

                        int var72 = 1519267069 ^ var60;
                        throw new RuntimeException("double");
                     }

                     var60 ^= 1444208516;
                     byte var41 = (byte)(-1445558891 ^ var60);
                     if (var7 == var41) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1320430766) {
                           var60 = 1999434243 ^ var60;
                           return (boolean)((byte)(554010729 ^ var60));
                        }
                     } else {
                        label149:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var60)) {
                              case 116394756:
                                 var60 ^= 1735372486;
                              case 1409347930:
                                 byte var42 = (byte)(826725549 ^ var60);
                                 this.f2131 = (boolean)var42;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1976130207) {
                                    var60 ^= 1355241486;
                                    List var45 = var1.pipeline().names();
                                    String var5 = qzvgtxmpcq(m2149(), m2145(), var60);
                                    int var46 = var45.indexOf(var5);
                                    if (var7 <= var46) {
                                       var60 = 1160950640 ^ var60;
                                       return (boolean)((byte)(615727058 ^ var60));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 202138899) {
                                       break label177;
                                    }

                                    var60 ^= 276325764;
                                    C131.decompress(var1, var2);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -1882240717) {
                                       break label167;
                                    }

                                    var60 = 1078311341 ^ var60;
                                    ChannelPipeline var22 = var1.pipeline();
                                    String var48 = qzvgtxmpcq(m2148(), m2145(), var60);
                                    ChannelHandler var8 = var22.get(var48);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -1914534823) {
                                       break label161;
                                    }

                                    var60 = 182956676 ^ var60;
                                    ChannelPipeline var25 = var1.pipeline();
                                    String var49 = qzvgtxmpcq(m2153(), m2145(), var60);
                                    ChannelHandler var9 = var25.get(var49);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -622915463) {
                                       var60 = 549501398 ^ var60;
                                       ChannelPipeline var28 = var1.pipeline();
                                       var28.remove(var8);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -589635896) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -589635896) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != (77271459 ^ var60));

                                          int var10000 = 1475874547 ^ var60;
                                          throw new RuntimeException("double");
                                       }

                                       var60 = 1329617285 ^ var60;
                                       ChannelPipeline var31 = var1.pipeline();
                                       var31.remove(var9);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1495788830) {
                                          var60 ^= 1333877980;
                                          ChannelPipeline var34 = var1.pipeline();
                                          String var52 = qzvgtxmpcq(m2146(), m2145(), var60);
                                          String var54 = qzvgtxmpcq(m2147(), m2145(), var60);
                                          var34.addAfter(var52, var54, var8);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -623709184) {
                                             var60 = 2014404080 ^ var60;
                                             ChannelPipeline var37 = var1.pipeline();
                                             String var53 = qzvgtxmpcq(m2150(), m2145(), var60);
                                             String var55 = qzvgtxmpcq(m2151(), m2145(), var60);
                                             var37.addAfter(var53, var55, var9);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 441981827) {
                                                var60 = 1996241900 ^ var60;
                                                return (boolean)((byte)(364329117 ^ var60));
                                             }
                                             break label161;
                                          }
                                          break label177;
                                       }
                                    }
                                 }
                                 break label149;
                              case 878561818:
                                 break;
                              case 1917326457:
                              default:
                                 break label177;
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -622915463) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (1049625629 ^ var60)) {
                     int var73 = 1415216067 ^ var60;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1512690863 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (1027851560 ^ var60)) {
                        var73 = 1603252314 ^ var60;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1320430766 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (1822603111 ^ var60)) {
                           var73 = 1618824576 ^ var60;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1976130207 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (509322656 ^ var60)) {
                              var73 = 318661359 ^ var60;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1495788830 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (39763360 ^ var60)) {
                                 var73 = 1950840544 ^ var60;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 1669116123 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (1174294077 ^ var60)
                                    )
                                  {
                                    var73 = 1794649596 ^ var60;
                                    throw new IOException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -1882240717) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != (1678524270 ^ var60));

            int var68 = 457193495 ^ var60;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 202138899) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (1257027694 ^ var60)) {
               int var69 = 247783344 ^ var60;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -623709184 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (539060951 ^ var60)) {
                  var69 = 1120656109 ^ var60;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1380334368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (823885903 ^ var60)) {
                     var69 = 1025129802 ^ var60;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 441981827) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (734371191 ^ var60)) {
            int var65 = 975829356 ^ var60;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1914534823 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (1120581708 ^ var60)) {
               var65 = 1990457336 ^ var60;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 630849169 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (921021730 ^ var60)) {
                  var65 = 553676632 ^ var60;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      int var11 = 2020703868;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1014238237) {
         var11 = 1090224299;
         if (PipelineUtil.containsCause(var2, CancelCodecException.class)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 131859802) {
               return;
            }
         } else {
            var11 = 175477939;
            super.exceptionCaught(var1, var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1403823512) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 131859802) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1739741805 ^ var11)) {
               int var10000 = 759029035 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1403823512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1848922616 ^ var11)) {
                  var10000 = 1671678390 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 358523163 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1511289186 ^ var11)) {
                     var10000 = 220664195 ^ var11;
                     throw new IOException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -958643383) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 469225988
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1014238237
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 908803028
         );

         throw new IOException("double");
      }
   }

   static {
      f2134[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f2134[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f2134[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f2134[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f2134[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f2134[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f2134[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f2134[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f2134[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f2134[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f2134[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f2134[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f2134[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f2134[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f2134[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f2134[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f2134[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(-3993087515775621360L).nextInt();
      f2132 = -1798607706 ^ var3;
   }

   public static String qzvgtxmpcq(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m2145() {
      return new byte[]{
         91,
         63,
         24,
         101,
         110,
         119,
         8,
         85,
         105,
         27,
         79,
         85,
         16,
         103,
         4,
         105,
         83,
         16,
         113,
         22,
         94,
         120,
         39,
         7,
         39,
         69,
         113,
         85,
         86,
         88,
         50,
         101,
         79,
         91,
         17,
         38,
         39,
         79,
         7,
         48,
         57,
         31,
         39,
         69,
         95,
         29,
         67,
         86,
         87,
         127,
         6,
         31,
         81,
         1,
         9,
         12,
         6,
         57,
         26,
         62,
         60,
         48,
         28,
         23,
         78,
         15,
         108,
         111,
         45,
         77,
         88,
         89,
         61,
         10,
         104,
         11,
         106,
         127,
         64,
         15,
         9,
         39,
         54,
         85,
         89,
         2,
         28
      };
   }

   private static byte[] m2146() {
      return new byte[]{-111, -11, 32, 63, 94, 47, 58, 14, 93, 95, 122, 31, 41, 50, 51, 40, 101, 87};
   }

   private static byte[] m2147() {
      return new byte[]{-111, -11, 32, 42, 94, 41, 58, 2, 93, 2, 122, 8, 41, 57, 51, 56, 101, 75, 69, 71, 102, 36, 23, 66};
   }

   private static byte[] m2148() {
      return new byte[]{-99, -13, 44, 39, 92, 42, 49, 3, 88, 14, 124, 4, 36, 59, 48, 51, 100, 78, 73, 65, 106, 41, 21, 65};
   }

   private static byte[] m2149() {
      return new byte[]{-108, -10, 43, 38, 86, 38, 56, 4, 80, 14, 126, 6, 35, 60, 60, 50, 99, 79, 72, 74, 111, 43, 20, 64};
   }

   private static byte[] m2150() {
      return new byte[]{-108, -10, 46, 52, 86, 36, 56, 2, 95, 64, 126, 14, 38, 34, 60, 45, 99, 65, 71, 81, 111, 61};
   }

   private static byte[] m2151() {
      return new byte[]{-108, -10, 46, 38, 86, 40, 56, 0, 95, 2, 126, 7, 38, 55, 60, 60, 99, 75, 71, 70, 111, 43, 17, 64};
   }

   private static byte[] m2152() {
      return new byte[]{-111, -16, 44, 54, 95, 47, 60, 12, 89, 95, 127, 22, 39, 54, 48, 42, 103, 83};
   }

   private static byte[] m2153() {
      return new byte[]{-100, -7, 45, 43, 89, 41, 59, 13, 88, 15, 118, 4, 40, 53, 51, 57, 106, 78, 72, 75, 107, 37, 16, 66};
   }

   private static int m2154(int var0, int var1) {
      return var0 ^ var1;
   }
}
