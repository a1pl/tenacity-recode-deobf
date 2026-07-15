package a.core.interface;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public interface C387 {
   Minecraft mc = Minecraft.getMinecraft();
   IFontRenderer fr;
   Tessellator tessellator;
   WorldRenderer worldrenderer;
   C150.FontType tenacityFont;
   C150.FontType iconFont;
   C150.FontType neverloseFont;
   C150.FontType tahomaFont;
   C150.FontType rubikFont;
   C213 tenacityFont12;
   C213 tenacityFont14;
   C213 tenacityFont16;
   C213 tenacityFont18;
   C213 tenacityFont20;
   C213 tenacityFont22;
   C213 tenacityFont24;
   C213 tenacityFont26;
   C213 tenacityFont28;
   C213 tenacityFont32;
   C213 tenacityFont40;
   C213 tenacityFont80;
   C213 tenacityBoldFont14;
   C213 tenacityBoldFont16;
   C213 tenacityBoldFont18;
   C213 tenacityBoldFont20;
   C213 tenacityBoldFont22;
   C213 tenacityBoldFont24;
   C213 tenacityBoldFont26;
   C213 tenacityBoldFont28;
   C213 tenacityBoldFont32;
   C213 tenacityBoldFont40;
   C213 tenacityBoldFont80;
   C213 iconFont16;
   C213 iconFont20;
   C213 iconFont26;
   C213 iconFont35;
   C213 iconFont40;

   static void setMotion(double var0) {
      int var19 = 825339221;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1987220823) {
         var19 = 612685254;
         EntityPlayerSP var5 = mc.thePlayer;
         double var8 = var5.motionX;
         double var10 = var8 * var0;
         var5.motionX = var10;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 606514737) {
            var19 = 1834707894;
            EntityPlayerSP var7 = mc.thePlayer;
            double var12 = var7.motionZ;
            double var14 = var12 * var0;
            var7.motionZ = var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1792761267) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1792761267) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1567184588 ^ var19)) {
            int var10000 = 1929241138 ^ var19;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 606514737 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1986746468 ^ var19)) {
               var10000 = 1591800060 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1987220823 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (472284364 ^ var19)) {
                  var10000 = 90852485 ^ var19;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   static {
      int var86 = 859982086;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -1710077903) {
         var86 = 2033401380;
         fr = mc.fontRendererObj;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -912658141) {
            label341: {
               label340: {
                  label339: {
                     label338: {
                        label337: {
                           label336: {
                              label335: {
                                 var86 = 1319753882;
                                 tessellator = Tessellator.getInstance();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 1968096466) {
                                    var86 = 1414161662;
                                    worldrenderer = tessellator.getWorldRenderer();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -1571608590) {
                                       break label335;
                                    }

                                    var86 = 117070655;
                                    tenacityFont = C150.FontType.TENACITY;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 936565240) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 936565240) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1270278393);

                                       throw new RuntimeException("double");
                                    }

                                    var86 = 1313627107;
                                    iconFont = C150.FontType.ICON;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1919082266) {
                                       break label336;
                                    }

                                    var86 = 2118722620;
                                    neverloseFont = C150.FontType.NEVERLOSE;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -230088221) {
                                       break label335;
                                    }

                                    var86 = 570782405;
                                    tahomaFont = C150.FontType.TAHOMA;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 271291945) {
                                       break label337;
                                    }

                                    var86 = 1760893302;
                                    rubikFont = C150.FontType.RUBIK;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1202244531) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1202244531) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1415901361);

                                       throw new RuntimeException("double");
                                    }

                                    var86 = 269917185;
                                    C150.FontType var12 = tenacityFont;
                                    byte var1 = 12;
                                    tenacityFont12 = var12.size(var1);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -2135629816) {
                                       break label338;
                                    }

                                    var86 = 593731670;
                                    C150.FontType var14 = tenacityFont;
                                    byte var68 = 14;
                                    tenacityFont14 = var14.size(var68);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 454886065) {
                                       break label338;
                                    }

                                    var86 = 551598580;
                                    C150.FontType var16 = tenacityFont;
                                    byte var69 = 16;
                                    tenacityFont16 = var16.size(var69);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 117821345) {
                                       var86 = 185358170;
                                       C150.FontType var18 = tenacityFont;
                                       byte var70 = 18;
                                       tenacityFont18 = var18.size(var70);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1482865360) {
                                          break label337;
                                       }

                                       var86 = 1504478194;
                                       C150.FontType var20 = tenacityFont;
                                       byte var71 = 20;
                                       tenacityFont20 = var20.size(var71);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -849076334) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -849076334) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1510951143);

                                          throw new IOException("double");
                                       }

                                       var86 = 688597587;
                                       C150.FontType var22 = tenacityFont;
                                       byte var72 = 22;
                                       tenacityFont22 = var22.size(var72);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1213813401) {
                                          break label339;
                                       }

                                       var86 = 1210484465;
                                       C150.FontType var24 = tenacityFont;
                                       byte var73 = 24;
                                       tenacityFont24 = var24.size(var73);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1093941130) {
                                          break label340;
                                       }

                                       var86 = 1262145421;
                                       C150.FontType var26 = tenacityFont;
                                       byte var74 = 26;
                                       tenacityFont26 = var26.size(var74);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1507228778) {
                                          break label335;
                                       }

                                       var86 = 274000428;
                                       C150.FontType var28 = tenacityFont;
                                       byte var75 = 28;
                                       tenacityFont28 = var28.size(var75);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -2102963872) {
                                          break label336;
                                       }

                                       var86 = 1624045663;
                                       C150.FontType var30 = tenacityFont;
                                       byte var76 = 32;
                                       tenacityFont32 = var30.size(var76);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 107463419) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 107463419) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1958240757);

                                          throw new RuntimeException("double");
                                       }

                                       var86 = 1343917658;
                                       C150.FontType var32 = tenacityFont;
                                       byte var77 = 40;
                                       tenacityFont40 = var32.size(var77);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -2133560622) {
                                          break label336;
                                       }

                                       var86 = 1320738838;
                                       C150.FontType var34 = tenacityFont;
                                       byte var78 = 80;
                                       tenacityFont80 = var34.size(var78);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1975976114) {
                                          break label339;
                                       }

                                       var86 = 65213822;
                                       tenacityBoldFont14 = tenacityFont14.getBoldFont();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 521710576) {
                                          break label341;
                                       }

                                       var86 = 675364596;
                                       tenacityBoldFont16 = tenacityFont16.getBoldFont();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1107949473) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1107949473) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 354019754);

                                          throw new RuntimeException("double");
                                       }

                                       var86 = 1869796691;
                                       tenacityBoldFont18 = tenacityFont18.getBoldFont();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 2073471643) {
                                          break label335;
                                       }

                                       var86 = 1828246273;
                                       tenacityBoldFont20 = tenacityFont20.getBoldFont();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1741068299) {
                                          break label341;
                                       }

                                       var86 = 1032513218;
                                       tenacityBoldFont22 = tenacityFont22.getBoldFont();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -329828847) {
                                          break label338;
                                       }

                                       var86 = 1330391574;
                                       tenacityBoldFont24 = tenacityFont24.getBoldFont();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 2053198002) {
                                          break label340;
                                       }

                                       var86 = 1608783651;
                                       tenacityBoldFont26 = tenacityFont26.getBoldFont();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -14632678) {
                                          break label336;
                                       }

                                       var86 = 103287393;
                                       tenacityBoldFont28 = tenacityFont28.getBoldFont();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 826299144) {
                                          break label340;
                                       }

                                       var86 = 1803663765;
                                       tenacityBoldFont32 = tenacityFont32.getBoldFont();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1544408235) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1544408235) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 501605959);

                                          throw new IOException("double");
                                       }

                                       var86 = 568989692;
                                       tenacityBoldFont40 = tenacityFont40.getBoldFont();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 256950241) {
                                          var86 = 798456647;
                                          tenacityBoldFont80 = tenacityFont80.getBoldFont();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 2092685881) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 2092685881) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 472784558);

                                             throw new IOException("double");
                                          }

                                          var86 = 332806415;
                                          C150.FontType var58 = iconFont;
                                          byte var79 = 16;
                                          iconFont16 = var58.size(var79);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -1632515976) {
                                             var86 = 2123026361;
                                             C150.FontType var60 = iconFont;
                                             byte var80 = 20;
                                             iconFont20 = var60.size(var80);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -195658293) {
                                                var86 = 2084062183;
                                                C150.FontType var62 = iconFont;
                                                byte var81 = 26;
                                                iconFont26 = var62.size(var81);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -507371717) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -507371717) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 427096174);

                                                   throw new IOException("double");
                                                }

                                                var86 = 2104971904;
                                                C150.FontType var64 = iconFont;
                                                byte var82 = 35;
                                                iconFont35 = var64.size(var82);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -340093949) {
                                                   C150.FontType var66 = iconFont;
                                                   byte var83 = 40;
                                                   iconFont40 = var66.size(var83);
                                                   return;
                                                }
                                             }
                                             break label341;
                                          }
                                          break label337;
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 117821345) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (978431051 ^ var86)) {
                                       int var10000 = 408716849 ^ var86;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 1968096466
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1339659196 ^ var86)) {
                                          var10000 = 2118231982 ^ var86;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 256950241
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (187152748 ^ var86)) {
                                             var10000 = 1643356999 ^ var86;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -230088221) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1531668960 ^ var86)) {
                                    int var125 = 1199783263 ^ var86;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 1507228778
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (2011969131 ^ var86)) {
                                       var125 = 391491272 ^ var86;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 2073471643
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1089746178 ^ var86)) {
                                          var125 = 1675003025 ^ var86;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -1571608590
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1495163948 ^ var86)) {
                                             var125 = 1601166955 ^ var86;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -2102963872) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (622023946 ^ var86)) {
                                 int var121 = 1784932725 ^ var86;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -2133560622
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1951316551 ^ var86)) {
                                    var121 = 1275318896 ^ var86;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 1919082266
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (760378288 ^ var86)) {
                                       var121 = 1277625781 ^ var86;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -14632678
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (648927327 ^ var86)) {
                                          var121 = 766507290 ^ var86;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -1632515976) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (910549044 ^ var86)) {
                              int var118 = 908762354 ^ var86;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 271291945 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1353002092 ^ var86)) {
                                 var118 = 407035310 ^ var86;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 1482865360 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (2097273061 ^ var86)
                                    )
                                  {
                                    var118 = 1435549471 ^ var86;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 454886065) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (694966560 ^ var86)) {
                           int var115 = 1937691787 ^ var86;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -329828847 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1277741245 ^ var86)) {
                              var115 = 1424392672 ^ var86;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -2135629816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (502931966 ^ var86)) {
                                 var115 = 2083580164 ^ var86;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1213813401) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (229496252 ^ var86)) {
                        int var113 = 1269265958 ^ var86;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 1975976114 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (581122587 ^ var86)) {
                           var113 = 1762808789 ^ var86;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 826299144) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1787265915 ^ var86)) {
                     int var110 = 1872149485 ^ var86;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 2053198002 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1879374640 ^ var86)) {
                        var110 = 1231183593 ^ var86;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 1093941130 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1552915078 ^ var86)) {
                           var110 = 1507593463 ^ var86;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -195658293) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (115114155 ^ var86)) {
                  int var106 = 2018594039 ^ var86;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 521710576 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1696938695 ^ var86)) {
                     var106 = 1792899793 ^ var86;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == -340093949 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (1902891440 ^ var86)) {
                        var106 = 1322454497 ^ var86;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == 1741068299 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) == (896519000 ^ var86)) {
                           var106 = 291496355 ^ var86;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -912658141) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 1625117576);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != -1710077903) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var86) != 929741756);

         throw new IOException("double");
      }
   }

   static String sfsytvnlot(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m2368() {
      return new byte[]{53, 124, 88, 7, 24, 126, 127, 66, 126, 51, 44, 36, 72, 83, 12, 19, 78, 79, 112};
   }
}
