package a.core.util;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelDecoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

@Sharable
public class C152 extends MessageToMessageDecoder<ByteBuf> {
   private final UserConnection f858;
   private boolean f859;
   private boolean f860;
   private static int f861;
   private transient int f862;
   private static byte[] f863 = m721();
   private static String[] f864 = new String[15];

   public C152(UserConnection var1) {
      int var7 = 1878901354;
      super();
      m730(var7, 205324995);
      var7 = 1673576617;
      this.f862 = 606392809 ^ f861;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
            case 21304967:
               var7 = 34042309;
            case 1663288578:
               var7 = 1418307591 ^ var7;
               this.f858 = var1;
               int var10000 = 303827641 ^ var7;
               return;
            case 588246141:
            default:
               throw new IllegalAccessException();
            case 1800429589:
         }
      }
   }

   public UserConnection getInfo() {
      int var5 = 1859155885;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1988345195) {
         return this.f858;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1988345195) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2029922091
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1505990570
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2098056155
         );

         throw new IllegalAccessException();
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      int var57;
      var57 = 2035908666;
      label380:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -892599853) {
         var57 = 1840791383;
         if (this.f860) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1841429179) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1841429179) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 829802156);

               throw new IllegalAccessException("double");
            }

            var57 = 1922687091;
            boolean var5 = false;
            this.f860 = var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1798372453) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1798372453) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1706975885);

               throw new IllegalAccessException("double");
            }

            var57 = 1635743635;
            ByteBuf var44 = var2.retain();
            var3.add(var44);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 201047195) {
               return;
            }
         } else {
            var57 = m730(var57, 1913016977);
            if (this.f858.checkIncomingPacket() == (532573638 ^ var57)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -34378192) {
                  int var92 = 1881297646 ^ var57;
                  throw CancelDecoderException.generate(null);
               }
            } else {
               var57 ^= 747338683;
               if (this.f858.shouldTransformPacket() == (859117181 ^ var57)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1716997143) {
                     var57 = 1455412008 ^ var57;
                     ByteBuf var46 = var2.retain();
                     var3.add(var46);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 743844523) {
                        int var91 = 458664133 ^ var57;
                        return;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 743844523) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (631467295 ^ var57));

                     int var90 = 1936004814 ^ var57;
                     throw new IllegalAccessException("double");
                  }
               } else {
                  label414: {
                     label373: {
                        label372: {
                           label371: {
                              label420: {
                                 label416: {
                                    label367:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57)) {
                                          case 53930151:
                                             var57 ^= 1197633496;
                                          case 1646687173:
                                             ByteBuf var24 = var1.alloc().buffer();
                                             ByteBuf var7 = var24.writeBytes(var2);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1564750549) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1564750549) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (2038938847 ^ var57));

                                                int var89 = 1024726848 ^ var57;
                                                throw new IllegalAccessException("double");
                                             }

                                             var57 ^= 840956216;

                                             label385: {
                                                Throwable var10000;
                                                label360: {
                                                   label359: {
                                                      label358: {
                                                         label357: {
                                                            label356: {
                                                               label355: {
                                                                  label386: {
                                                                     byte var8;
                                                                     try {
                                                                        var8 = this.m720(var1, var7);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 843318506) {
                                                                           break label416;
                                                                        }

                                                                        var57 ^= 2058758127;
                                                                        UserConnection var29 = this.f858;
                                                                        Function var54 = CancelDecoderException::generate;
                                                                        var29.transformIncoming(var7, var54);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -403358831) {
                                                                           break label420;
                                                                        }
                                                                     } catch (Throwable var63) {
                                                                        var10000 = var63;
                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var57)) {
                                                                           case -1382256277:
                                                                              break label386;
                                                                           case -403358831:
                                                                              break label357;
                                                                           case 514834681:
                                                                              break label356;
                                                                           case 843318506:
                                                                              break label355;
                                                                           case 1142695291:
                                                                              break label359;
                                                                           case 1319769139:
                                                                              break label358;
                                                                           default:
                                                                              throw new IOException("Error in hash");
                                                                        }
                                                                     }

                                                                     var57 ^= 1417487325;
                                                                     if (var8 != (1753449647 ^ var57)) {
                                                                        try {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1142695291) {
                                                                              break label371;
                                                                           }

                                                                           var57 ^= 22464041;
                                                                           C131.compress(var1, var7);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1319769139) {
                                                                              break label372;
                                                                           }

                                                                           var57 ^= 476499115;
                                                                           byte var51 = (byte)(1974701612 ^ var57);
                                                                           this.f860 = (boolean)var51;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1382256277) {
                                                                              break label373;
                                                                           }
                                                                        } catch (Throwable var62) {
                                                                           var10000 = var62;
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var57)) {
                                                                              case -1382256277:
                                                                                 break label386;
                                                                              case -403358831:
                                                                                 break label357;
                                                                              case 514834681:
                                                                                 break label356;
                                                                              case 843318506:
                                                                                 break label355;
                                                                              case 1142695291:
                                                                                 break label359;
                                                                              case 1319769139:
                                                                                 break label358;
                                                                              default:
                                                                                 throw new IOException("Error in hash");
                                                                           }
                                                                        }

                                                                        var57 ^= 1449555506;
                                                                     } else {
                                                                        var57 ^= 1263959216;
                                                                     }

                                                                     try {
                                                                        ByteBuf var53 = var7.retain();
                                                                        var3.add(var53);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 514834681) {
                                                                           break label420;
                                                                        }
                                                                        break label385;
                                                                     } catch (Throwable var61) {
                                                                        var10000 = var61;
                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var57)) {
                                                                           case -1382256277:
                                                                              break;
                                                                           case -403358831:
                                                                              break label357;
                                                                           case 514834681:
                                                                              break label356;
                                                                           case 843318506:
                                                                              break label355;
                                                                           case 1142695291:
                                                                              break label359;
                                                                           case 1319769139:
                                                                              break label358;
                                                                           default:
                                                                              throw new IOException("Error in hash");
                                                                        }
                                                                     }
                                                                  }

                                                                  var57 = 1316896937 ^ var57;
                                                                  break label360;
                                                               }

                                                               var57 = 2105888281 ^ var57;
                                                               break label360;
                                                            }

                                                            var57 = m730(var57, 404240027);
                                                            break label360;
                                                         }

                                                         var57 = 120809974 ^ var57;
                                                         break label360;
                                                      }

                                                      var57 = 1377340418 ^ var57;
                                                      break label360;
                                                   }

                                                   var57 = m730(var57, 1397639723);
                                                }

                                                Throwable var9;
                                                while (true) {
                                                   try {
                                                      var9 = var10000;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -563186655) {
                                                         break label380;
                                                      }
                                                      break;
                                                   } catch (Throwable var60) {
                                                      var10000 = var60;
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var57)) {
                                                         case -563186655:
                                                            var57 = m730(var57, 0);
                                                            break;
                                                         default:
                                                            throw new IOException("Error in hash");
                                                      }
                                                   }
                                                }

                                                var57 = 568565669 ^ var57;
                                                var7.release();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -781022968) {
                                                   int var76 = 1578557698 ^ var57;
                                                   throw var9;
                                                }
                                                break label371;
                                             }

                                             var57 = 2026117041 ^ var57;
                                             var7.release();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -661684878) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -661684878) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (1224156127 ^ var57));

                                                int var82 = 1443049813 ^ var57;
                                                throw new IllegalAccessException("double");
                                             }

                                             var57 = 1388491888 ^ var57;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1318772464) {
                                                var57 = 699968200 ^ var57;

                                                label263: {
                                                   label262: {
                                                      label261: {
                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57) != 248578929) {
                                                               throw null;
                                                            }
                                                         } catch (IllegalAccessException var59) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var57)) {
                                                               case -1205005024:
                                                                  break label262;
                                                               case 56592561:
                                                                  break label261;
                                                               default:
                                                                  throw new IllegalAccessException("Error in hash");
                                                            }
                                                         }

                                                         try {
                                                            throw new IllegalAccessException();
                                                         } catch (IllegalAccessException var58) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var57)) {
                                                               case -1205005024:
                                                                  break label262;
                                                               case 56592561:
                                                                  break;
                                                               default:
                                                                  throw new IllegalAccessException("Error in hash");
                                                            }
                                                         }
                                                      }

                                                      var57 = 1569550060 ^ var57;
                                                      break label263;
                                                   }

                                                   var57 = m730(var57, 1793277278);
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -281739309) {
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57)) {
                                                         case 65972242:
                                                            int var81 = 609597232 ^ var57;
                                                            return;
                                                         case 807237724:
                                                            break;
                                                         case 1341028043:
                                                            return;
                                                         case 1726826731:
                                                         default:
                                                            break label414;
                                                      }
                                                   }
                                                }
                                                break label416;
                                             }
                                          case 739072534:
                                          default:
                                             break label367;
                                          case 2069000063:
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1318772464) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (1596107021 ^ var57));

                                    int var80 = 553063028 ^ var57;
                                    throw new RuntimeException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -281739309) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (888105923 ^ var57)) {
                                       int var87 = 651411353 ^ var57;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 843318506
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (646862589 ^ var57)) {
                                          var87 = 879197702 ^ var57;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 56592561) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (308972844 ^ var57)) {
                                    int var83 = 939151286 ^ var57;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 566591770
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1971525753 ^ var57)) {
                                       var83 = 232021794 ^ var57;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -403358831
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1777195624 ^ var57)) {
                                          var83 = 756528438 ^ var57;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 514834681
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (656927666 ^ var57)) {
                                             var83 = 864366829 ^ var57;
                                             throw new IOException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -781022968) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (848704578 ^ var57)) {
                                 int var74 = 370412617 ^ var57;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1142695291 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (631276819 ^ var57)) {
                                    var74 = 2052109555 ^ var57;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 2095184195) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1399148471 ^ var57)) {
                              int var71 = 1661450699 ^ var57;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1319769139 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (391149281 ^ var57)) {
                                 var71 = 1459209559 ^ var57;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -152867709 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (255165868 ^ var57)) {
                                    var71 = 1352048852 ^ var57;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1382256277) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (1847575018 ^ var57));

                     int var70 = 1515756546 ^ var57;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -34378192) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1562745253 ^ var57)) {
               int var93 = 22607536 ^ var57;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 201047195 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1569990414 ^ var57)) {
                  var93 = 2042568915 ^ var57;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1716997143 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1044075340 ^ var57)) {
                     var93 = 102910198 ^ var57;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -845593006) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1702532812 ^ var57)) {
            int var77 = 1250957348 ^ var57;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -563186655 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1621759747 ^ var57)) {
               var77 = 1848944683 ^ var57;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -892599853 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1520726675 ^ var57)) {
                  var77 = 1350462356 ^ var57;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   private boolean m720(ChannelHandlerContext var1, ByteBuf var2) throws InvocationTargetException {
      int var60;
      label140: {
         label139: {
            label138: {
               var60 = 916511593;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1257841847) {
                  var60 = 709478484;
                  if (this.f859) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 1380860577) {
                        return false;
                     }
                     break label140;
                  }

                  var60 = 258746029;
                  List var14 = var1.pipeline().names();
                  String var4 = xchozsdrod(m723(), var60);
                  int var7 = var14.indexOf(var4);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 2069968232) {
                     break label138;
                  }

                  var60 = 1216700533;
                  byte var41 = -1;
                  if (var7 == var41) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 1143669674) {
                        return false;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -221463528) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 1124203308
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 1143669674
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 1896953837
                     );

                     throw new RuntimeException("double");
                  }

                  var60 = 1340583030;
                  boolean var42 = true;
                  this.f859 = var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 2134729650) {
                     var60 = 384780488;
                     List var45 = var1.pipeline().names();
                     String var5 = xchozsdrod(m724(), var60);
                     int var46 = var45.indexOf(var5);
                     if (var7 <= var46) {
                        var60 = m730(var60, 146202443);
                        return (boolean)((byte)(509187971 ^ var60));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -1216723392) {
                        break label139;
                     }

                     var60 = 366860321;
                     C131.decompress(var1, var2);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -1360084728) {
                        break label138;
                     }

                     var60 = 1268986148;
                     ChannelPipeline var21 = var1.pipeline();
                     String var48 = xchozsdrod(m722(), var60);
                     ChannelHandler var8 = var21.get(var48);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 1561954594) {
                        var60 = 726343776;
                        ChannelPipeline var24 = var1.pipeline();
                        String var49 = xchozsdrod(m729(), var60);
                        ChannelHandler var9 = var24.get(var49);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 1515782913) {
                           var60 = 1557940280;
                           ChannelPipeline var27 = var1.pipeline();
                           var27.remove(var8);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -421379646) {
                              break label139;
                           }

                           var60 = 499458341;
                           ChannelPipeline var30 = var1.pipeline();
                           var30.remove(var9);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -299300568) {
                              break label140;
                           }

                           var60 = 629161107;
                           ChannelPipeline var33 = var1.pipeline();
                           String var52 = xchozsdrod(m727(), var60);
                           String var54 = xchozsdrod(m728(), var60);
                           var33.addAfter(var52, var54, var8);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 738321561) {
                              break label138;
                           }

                           var60 = 795961934;
                           ChannelPipeline var36 = var1.pipeline();
                           String var53 = xchozsdrod(m725(), var60);
                           String var55 = xchozsdrod(m726(), var60);
                           var36.addAfter(var53, var55, var9);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 2072728177) {
                              return true;
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != 1515782913) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (2135143672 ^ var60)) {
                     int var10000 = 939194072 ^ var60;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 2072728177 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (711372311 ^ var60)) {
                        var10000 = 287967920 ^ var60;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 1561954594 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (785343741 ^ var60)) {
                           var10000 = 1043117441 ^ var60;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1257841847 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (1833992254 ^ var60)) {
                              var10000 = 280742143 ^ var60;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 2134729650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (1327268151 ^ var60)) {
                                 var10000 = 1225246106 ^ var60;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -1360084728) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (306696512 ^ var60)) {
                  int var71 = 129838422 ^ var60;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 738321561 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (1665502728 ^ var60)) {
                     var71 = 1564335718 ^ var60;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 2069968232 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (298090164 ^ var60)) {
                        var71 = 1437249613 ^ var60;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -421379646) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (413420805 ^ var60)) {
               int var69 = 406842063 ^ var60;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -1216723392 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (109520974 ^ var60)) {
                  var69 = 2114474730 ^ var60;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) != -1115527766) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (979875853 ^ var60)) {
            int var74 = 1577719501 ^ var60;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == 1380860577 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (281706445 ^ var60)) {
               var74 = 850086567 ^ var60;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == -299300568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var60) == (972116284 ^ var60)) {
                  var74 = 229418917 ^ var60;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      int var11 = 381036411;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1246676008) {
         var11 = 1899345783;
         if (PipelineUtil.containsCause(var2, CancelCodecException.class)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1985102917) {
               return;
            }
         } else {
            var11 = 2005073406;
            super.exceptionCaught(var1, var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1139281933) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -193035357) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (329223700 ^ var11)) {
               int var10000 = 882075135 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1985102917 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (368069386 ^ var11)) {
                  var10000 = 1043041190 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1139281933 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (386469108 ^ var11)) {
                     var10000 = 1683175460 ^ var11;
                     throw new RuntimeException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1246676008) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1977410064);

         throw new IllegalAccessException("double");
      }
   }

   static {
      f864[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f864[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f864[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f864[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f864[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f864[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f864[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f864[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f864[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f864[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f864[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f864[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f864[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f864[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f864[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(2759978493628816192L).nextInt();
      f861 = -1557664708 ^ var3;
   }

   public static String xchozsdrod(byte[] var0, int var1) {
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
         byte[] var28 = f863;
         int var35 = f863.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m721() {
      return new byte[]{
         42,
         68,
         108,
         11,
         99,
         2,
         8,
         95,
         99,
         72,
         4,
         124,
         40,
         115,
         24,
         43,
         86,
         110,
         65,
         70,
         58,
         104,
         90,
         36,
         16,
         44,
         68,
         83,
         121,
         74,
         104,
         104,
         64,
         5,
         90,
         90,
         9,
         18,
         76,
         94,
         126,
         116,
         17,
         57,
         61,
         20,
         22,
         90,
         114,
         122,
         118,
         125,
         73,
         19,
         14,
         15,
         98,
         28,
         115,
         122,
         55,
         58,
         4,
         100,
         120,
         15,
         51,
         109,
         90,
         4,
         69,
         31,
         65,
         119,
         29,
         29,
         12,
         51,
         109,
         127,
         30,
         70,
         124,
         35,
         50,
         20,
         76,
         46,
         105,
         9,
         108,
         16,
         107,
         72,
         79,
         77,
         49,
         9,
         19,
         91,
         11,
         92,
         114,
         96,
         39,
         117,
         14,
         97,
         10,
         39,
         60,
         56,
         43,
         41,
         55,
         92,
         65,
         15,
         47
      };
   }

   private static byte[] m722() {
      return new byte[]{-27, -119, 90, 69, 90, 83, 62, 15, 87, 93, 53, 43, 30, 37, 33, 112, 96, 48, 117, 26, 11, 63, 108, 110};
   }

   private static byte[] m723() {
      return new byte[]{-26, -114, 84, 88, 87, 81, 56, 14, 90, 21, 49, 41, 31, 55, 46, 105, 100, 50, 115, 0, 2, 44};
   }

   private static byte[] m724() {
      return new byte[]{-25, -125, 88, 74, 91, 91, 60, 6, 91, 86, 60, 44, 31, 46, 40, 124, 110, 57, 114, 26, 14, 58, 98, 102};
   }

   private static byte[] m725() {
      return new byte[]{-29, -126, 89, 86, 85, 86, 49, 15, 87, 16, 61, 36, 17, 53, 41, 96, 101, 63, 118, 12, 15, 34};
   }

   private static byte[] m726() {
      return new byte[]{-29, -126, 89, 68, 85, 90, 49, 13, 87, 82, 61, 45, 17, 32, 41, 113, 101, 53, 118, 27, 15, 52, 108, 103};
   }

   private static byte[] m727() {
      return new byte[]{-30, -119, 85, 89, 85, 92, 57, 2, 84, 14, 54, 55, 25, 32, 41, 105, 102, 42};
   }

   private static byte[] m728() {
      return new byte[]{-30, -119, 85, 76, 85, 90, 57, 14, 84, 83, 54, 32, 25, 43, 41, 121, 102, 54, 119, 16, 3, 60, 108, 103};
   }

   private static byte[] m729() {
      return new byte[]{-29, -119, 90, 78, 87, 88, 63, 9, 85, 82, 54, 46, 27, 34, 43, 127, 97, 55, 118, 16, 12, 62, 110, 101};
   }

   private static int m730(int var0, int var1) {
      return var1 ^ var0;
   }
}
