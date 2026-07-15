package a.core.util;

import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C131 {
   public static final String HANDLER_DECODER_NAME = "via-decoder";
   public static final String HANDLER_ENCODER_NAME = "via-encoder";
   private static int f739;
   private transient int f740;
   private static String f741 = ByteBuffer.wrap(m548()).asCharBuffer().toString();
   private static String[] f742 = new String[18];

   public C131() {
      this.f740 = 1387381061 ^ f739;
   }

   public static void decompress(ChannelHandlerContext var0, ByteBuf var1) throws InvocationTargetException {
      int var43;
      label230: {
         label229: {
            label228: {
               var43 = 782462057;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1964729161) {
                  var43 = 130627392;
                  ChannelPipeline var8 = var0.pipeline();
                  String var3 = wthfwliwuk(m546(), var43);
                  ChannelHandler var5 = var8.get(var3);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1045019136) {
                     break label228;
                  }

                  var43 = 665031108;
                  ByteBuf var29;
                  if (!(var5 instanceof MessageToMessageDecoder)) {
                     var43 = 547913420;
                     ByteToMessageDecoder var26 = (ByteToMessageDecoder)var5;
                     List var27 = PipelineUtil.callDecode(var26, var0, var1);
                     byte var34 = 0;
                     var29 = (ByteBuf)var27.get(var34);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 88340065) {
                        break label229;
                     }

                     var43 = 676218602;
                  } else {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1025281569) {
                        break label229;
                     }

                     var43 = 88005878;
                     MessageToMessageDecoder var13 = (MessageToMessageDecoder)var5;
                     List var14 = PipelineUtil.callDecode(var13, var0, var1);
                     byte var31 = 0;
                     var29 = (ByteBuf)var14.get(var31);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 704047024) {
                        break label228;
                     }

                     label222:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var43)) {
                           case 82504216:
                              var43 = 1588439417;
                              break label222;
                           case 523769023:
                              break;
                           case 906422252:
                           default:
                              break label228;
                           case 1073899317:
                              break label222;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var43) != 124790519) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var40) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var43)) {
                           case -177386550:
                              var43 ^= 1451969467;
                              break;
                           case 9714707:
                              var43 ^= 1748264256;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1094129168) {
                        break label228;
                     }

                     label214:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var43)) {
                           case 128220339:
                              var43 ^= 543728680;
                              break label214;
                           case 542679482:
                           default:
                              break label229;
                           case 2034546894:
                              break;
                           case 2139222727:
                              break label214;
                        }
                     }
                  }

                  ByteBuf var6 = var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1114781521) {
                     break label230;
                  }

                  var43 ^= 2020167031;

                  try {
                     ByteBuf var17 = var1.clear();
                     var17.writeBytes(var6);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -2127012630) {
                        break label230;
                     }
                  } catch (Throwable var42) {
                     Throwable var10000 = var42;
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var43)) {
                        case -2127012630:
                           var43 ^= 415485036;

                           while (true) {
                              Throwable var7;
                              try {
                                 var7 = var10000;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1193688970) {
                                    break label229;
                                 }
                              } catch (Throwable var41) {
                                 var10000 = var41;
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var43)) {
                                    case 1193688970:
                                       var43 = m549(var43, 0);
                                       continue;
                                    default:
                                       throw new IOException("Error in hash");
                                 }
                              }

                              var43 ^= 1462880978;
                              var29.release();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -22517480) {
                                 int var45 = 531341572 ^ var43;
                                 throw var7;
                              }
                              break label228;
                           }
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  var43 ^= 511673603;
                  var29.release();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1925477618) {
                     break label229;
                  }

                  var43 = 1749006599 ^ var43;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 859421897) {
                     var43 = m549(var43, 1183605846);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var43) != 197628554) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var39) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var43)) {
                           case 123379323:
                              var43 = m549(var43, 1116485658);
                              break;
                           case 388662306:
                              var43 = m549(var43, 1619147601);
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 322657961) {
                        int var48 = 530345337 ^ var43;
                        return;
                     }
                     break label229;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1964729161) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1705320762 ^ var43)) {
                     int var46 = 1941520600 ^ var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 859421897 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (2012188284 ^ var43)) {
                        var46 = 545807641 ^ var43;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 123379323) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1834108450 ^ var43)) {
                  int var59 = 2080673995 ^ var43;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -22517480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (365458619 ^ var43)) {
                     var59 = 1595106645 ^ var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 9714707 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1539796814 ^ var43)) {
                        var59 = 223164799 ^ var43;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 704047024 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (268079665 ^ var43)) {
                           var59 = 134711636 ^ var43;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1045019136 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (566240320 ^ var43)) {
                              var59 = 2019076669 ^ var43;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1094129168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1223411159 ^ var43)) {
                                 var59 = 1486315307 ^ var43;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 66412856 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1343337093 ^ var43)) {
                                    var59 = 1720538791 ^ var43;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1193688970) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1086210510 ^ var43)) {
               int var54 = 123038711 ^ var43;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 88340065 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (686294547 ^ var43)) {
                  var54 = 131562539 ^ var43;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 322657961 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1250382523 ^ var43)) {
                     var54 = 2044602315 ^ var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1025281569 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1205874271 ^ var43)) {
                        var54 = 2004683097 ^ var43;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1925477618 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (643018964 ^ var43)) {
                           var54 = 578870838 ^ var43;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -271043231) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1279497228 ^ var43)) {
            int var49 = 1400664761 ^ var43;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1114781521 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (2030142890 ^ var43)) {
               var49 = 707344206 ^ var43;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -177386550 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (356359567 ^ var43)) {
                  var49 = 960063491 ^ var43;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -2127012630 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1365100090 ^ var43)) {
                     var49 = 1794902460 ^ var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 388662306 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1924242065 ^ var43)) {
                        var49 = 847654388 ^ var43;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }
      }
   }

   public static void compress(ChannelHandlerContext var0, ByteBuf var1) throws Exception {
      int var27 = 1547390685;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -505776406) {
         ByteBuf var6;
         label168: {
            label155: {
               var27 = 570780187;
               var6 = var0.alloc().buffer();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 271274201) {
                  var27 = 394306545;

                  try {
                     ChannelPipeline var11 = var0.pipeline();
                     String var3 = wthfwliwuk(m547(), var27);
                     MessageToByteEncoder var13 = (MessageToByteEncoder)var11.get(var3);
                     PipelineUtil.callEncode(var13, var0, var1, var6);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1140514936) {
                        break label155;
                     }

                     var27 = 879706354;
                     ByteBuf var15 = var1.clear();
                     var15.writeBytes(var6);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1552283759) {
                        break label168;
                     }
                  } catch (Throwable var29) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27)) {
                        case -1552283759:
                           var27 ^= 1452488575;
                           break;
                        case -1140514936:
                           var27 = m549(var27, 1971115132);
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }

                     var6.release();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 400800875) {
                        int var10000 = 1472560244 ^ var27;
                        throw var29;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 271274201) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (2135416203 ^ var27)) {
                     int var33 = 1082439988 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 400800875 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (264185840 ^ var27)) {
                        var33 = 617790029 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1552283759 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1024972880 ^ var27)) {
                           var33 = 649699063 ^ var27;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1140514936) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 2056252899);

            throw new RuntimeException("double");
         }

         var27 = 527716999;
         var6.release();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -73231304) {
            var27 = 614909655;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 624309945) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 624309945) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 758374447);

               throw new IOException("double");
            }

            label108:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                  case 117638630:
                     var27 = 557333722;
                  case 801840503:
                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27) != 6083806) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var28) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27)) {
                           case 163702481:
                              var27 = m549(var27, 2043955221);
                              break;
                           case 1687097457:
                              var27 = m549(var27, 1954387649);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -949770630) {
                        int var39 = 1239979711 ^ var27;
                        return;
                     }
                     break label108;
                  case 1797604964:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -2010705024) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 2102979745);

                     throw new RuntimeException("double");
                  case 2129605369:
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -73231304) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (151300679 ^ var27)) {
               int var36 = 651056667 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -949770630 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (189960889 ^ var27)) {
                  var36 = 1875404741 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 163702481 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1849185950 ^ var27)) {
                     var36 = 1349697615 ^ var27;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -505776406) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 580198972);

         throw new RuntimeException("double");
      }
   }

   static {
      f742[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f742[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(2552850596189018979L).nextInt();
      f739 = 316326315 ^ var3;
   }

   public static String wthfwliwuk(byte[] var0, int var1) {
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
      String var29 = f741;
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

   private static byte[] m546() {
      return new byte[]{0, 0, 0, 10, 0, 0, 0, 0};
   }

   private static byte[] m547() {
      return new byte[]{0, 0, 0, 8, 0, 0, 0, 10};
   }

   private static byte[] m548() {
      return new byte[]{
         49, 87, 48, 83, 50, 84, 51, 86, 50, 92, 51, 64, 54, 64, 55, 86, 57, 65, 49, 64, 51, 90, 52, 92, 48, 91, 53, 68, 53, 65, 57, 81, 51, 67, 54, 70
      };
   }

   private static int m549(int var0, int var1) {
      return var0 ^ var1;
   }
}
