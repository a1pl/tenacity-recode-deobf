package a.core.render.fonts;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumChatFormatting;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C388 extends GuiScreen {
   private GuiScreen f2350;
   public C388.SlotList list;
   private static int f2351;
   private transient int f2352;
   private static String f2353 = ByteBuffer.wrap(m2377()).asCharBuffer().toString();
   private static String[] f2354 = new String[18];

   public C388(GuiScreen var1) {
      int var7 = 108909187;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
            case 102101799:
            case 293273494:
               var7 = 1142266097;
               this.f2352 = 993735678 ^ f2351;
               var7 = m2378(var7, 95804479);
               var7 = 302494733 ^ var7;
               this.f2350 = var1;
               int var10000 = 330829164 ^ var7;
               return;
            case 560429790:
               break;
            case 877574953:
            default:
               throw new IOException();
         }
      }
   }

   @Override
   public void initGui() {
      int var54 = 2129617086;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -142932493) {
         var54 = 64116759;
         super.initGui();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 512934072) {
            var54 = 1262177111;
            List var11 = this.buttonList;
            byte var3 = 1;
            int var21 = this.width;
            byte var5 = 2;
            int var22 = var21 / var5;
            byte var29 = 100;
            int var23 = var22 - var29;
            int var31 = this.height;
            byte var6 = 25;
            int var32 = var31 - var6;
            short var40 = 200;
            byte var7 = 20;
            String var8 = grsebopepn(m2369(), var54);
            GuiButton var2 = new GuiButton(var3, var23, var32, var40, var7, var8);
            var11.add(var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1507482298) {
               var54 = 1163636428;
               List var14 = this.buttonList;
               byte var19 = 2;
               int var25 = this.width;
               byte var33 = 2;
               int var26 = var25 / var33;
               short var34 = 180;
               int var27 = var26 - var34;
               int var36 = this.height;
               byte var41 = 25;
               int var37 = var36 - var41;
               byte var42 = 75;
               byte var45 = 20;
               String var47 = grsebopepn(m2370(), var54);
               GuiButton var17 = new GuiButton(var19, var27, var37, var42, var45, var47);
               var14.add(var17);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 719156834) {
                  var54 = 1327655692;
                  Minecraft var28 = mc;
                  int var39 = this.width;
                  int var44 = this.height;
                  byte var46 = 32;
                  int var49 = this.height;
                  byte var9 = 32;
                  int var50 = var49 - var9;
                  byte var51 = 10;
                  C388.SlotList var18 = new C388.SlotList(var28, var39, var44, var46, var50, var51);
                  this.list = var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 2031310946) {
                     return;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 2031310946) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 652402822);

                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -142932493) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1710616180 ^ var54)) {
            int var10000 = 1967766106 ^ var54;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 512934072 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (312974398 ^ var54)) {
               var10000 = 1599939837 ^ var54;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 865851819 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (186586359 ^ var54)) {
                  var10000 = 400581414 ^ var54;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 719156834 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (2078298091 ^ var54)) {
                     var10000 = 1146206971 ^ var54;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1507482298 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (898593051 ^ var54)) {
                        var10000 = 1684167367 ^ var54;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      int var19 = 566712;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 4533696) {
         var19 = 789342387;
         C388.SlotList var5 = this.list;
         var5.actionPerformed(var1);
         label74:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2019771801) {
            var19 = 1349937674;
            int var7 = var1.id;
            byte var12 = 1;
            if (var7 == var12) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -2085400494) {
                  break label74;
               }

               var19 = 1863178246;
               Minecraft var8 = mc;
               C57 var4 = new C57();
               GuiMultiplayer var13 = new GuiMultiplayer(var4);
               var8.displayGuiScreen(var13);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 2020524083) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 2020524083) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 419437373);

                  throw new RuntimeException("double");
               }

               var19 = 1248176485;
            } else {
               var19 = 1248176485;
            }

            int var10 = var1.id;
            byte var14 = (byte)(1248176487 ^ var19);
            if (var10 != var14) {
               m2378(var19, 91264847);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1395477290) {
               var19 = 1880202177 ^ var19;
               Minecraft var11 = mc;
               C226 var15 = new C226(this);
               var11.displayGuiScreen(var15);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -744385247) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -744385247) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (732119305 ^ var19));

                  int var27 = 1470526914 ^ var19;
                  throw new IOException("double");
               }

               int var26 = 1969294478 ^ var19;
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 2019771801) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1586880251 ^ var19)) {
               int var10000 = 1527221276 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1395477290 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1995405333 ^ var19)) {
                  var10000 = 1680805546 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2024403282 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1626096420 ^ var19)) {
                     var10000 = 16956558 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -2085400494 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (853288294 ^ var19)) {
                        var10000 = 1300424136 ^ var19;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 4533696) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 797085202);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      int var10 = 1027767765;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -367792471) {
         var10 = 1766878181;
         byte var4 = 1;
         if (var2 != var4) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1250123563) {
            var10 = 278737960;
            Minecraft var6 = mc;
            C57 var5 = new C57();
            GuiMultiplayer var7 = new GuiMultiplayer(var5);
            var6.displayGuiScreen(var7);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -2065063616) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -367792471) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (613428625 ^ var10)) {
            int var10000 = 909004740 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -2065063616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1003236875 ^ var10)) {
               var10000 = 1776802384 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1250123563 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1374374791 ^ var10)) {
                  var10000 = 406011435 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -623455943 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (781612210 ^ var10)) {
                     var10000 = 1753240438 ^ var10;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void handleMouseInput() throws IOException {
      int var6 = 1964719112;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1462116285) {
         var6 = 1280346863;
         this.list.handleMouseInput();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1652840314) {
            var6 = 1611223078;
            super.handleMouseInput();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 4882739) {
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 4882739) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 140341535);

            throw new RuntimeException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2021552703) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1690613286 ^ var6)) {
            int var10000 = 795486225 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1462116285 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (664852684 ^ var6)) {
               var10000 = 1208509841 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1652840314 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (78107866 ^ var6)) {
                  var10000 = 989181977 ^ var6;
                  throw new IOException();
               }
            }
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      int var166;
      label219: {
         label187: {
            label186: {
               label185: {
                  var166 = 1648573906;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 303689363) {
                     var166 = 1884664531;
                     C388.SlotList var19 = this.list;
                     var19.drawScreen(var1, var2, var3);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -2102552933) {
                        break label185;
                     }

                     var166 = 640940117;
                     GlStateManager.pushMatrix();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 832553641) {
                        break label186;
                     }

                     var166 = 1940597217;
                     GlStateManager.scale(2.0, 2.0, 2.0);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1655091445) {
                        var166 = 1063199250;
                        StringBuilder var22 = new StringBuilder();
                        EnumChatFormatting var58 = EnumChatFormatting.LIGHT_PURPLE;
                        StringBuilder var23 = var22.append(var58);
                        EnumChatFormatting var59 = EnumChatFormatting.BOLD;
                        StringBuilder var24 = var23.append(var59);
                        String var60 = grsebopepn(m2373(), var166);
                        String var12 = var24.append(var60).toString();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -84340591) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -84340591) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 706266957);

                           throw new IllegalAccessException("double");
                        }

                        var166 = 146772916;
                        IFontRenderer var62 = this.fontRendererObj;
                        float var94 = this.width;
                        IFontRenderer var121 = this.fontRendererObj;
                        float var122 = var121.getStringWidth(var12);
                        float var123 = var122 * 2.0F;
                        float var95 = var94 - var123;
                        int var97 = (int)(var95 / 4.0F);
                        byte var125 = 5;
                        byte var144 = -1;
                        this.drawString(var62, var12, var97, var125, var144);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1174183328) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1174183328) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 412541031);

                           throw new IllegalAccessException("double");
                        }

                        var166 = 241483201;
                        GlStateManager.popMatrix();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1931865608) {
                           break label185;
                        }

                        var166 = 687352921;
                        String var13 = C313.getProtocolById(C28.getInstance().getVersion()).getName();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1203856073) {
                           break label187;
                        }

                        var166 = 783370313;
                        String var14 = C313.getProtocolInfoById(C28.getInstance().getVersion()).getName();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1971995209) {
                           break label219;
                        }

                        var166 = 941997748;
                        String var15 = C313.getProtocolInfoById(C28.getInstance().getVersion()).getReleaseDate();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1053952607) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1053952607) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 904773161
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -951449752
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1522842987
                           );

                           throw new IllegalAccessException();
                        }

                        var166 = 394584636;
                        StringBuilder var40 = new StringBuilder();
                        String var63 = grsebopepn(m2375(), var166);
                        StringBuilder var41 = var40.append(var63);
                        StringBuilder var42 = var41.append(var13);
                        String var65 = grsebopepn(m2376(), var166);
                        StringBuilder var43 = var42.append(var65);
                        String var16 = var43.append(var14).toString();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1138290208) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1138290208) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 676452337);

                           throw new RuntimeException("double");
                        }

                        var166 = 167761334;
                        StringBuilder var46 = new StringBuilder();
                        String var67 = grsebopepn(m2374(), var166);
                        StringBuilder var47 = var46.append(var67);
                        String var17 = var47.append(var15).toString();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 1342090672) {
                           var166 = 466893128;
                           byte var50 = 5;
                           int var71 = this.fontRendererObj.FONT_HEIGHT;
                           int var51 = var50 + var71;
                           byte var72 = 2;
                           int var52 = var51 * var72;
                           byte var73 = 2;
                           int var18 = var52 + var73;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -559822272) {
                              break label187;
                           }

                           var166 = 169209700;
                           IFontRenderer var75 = this.fontRendererObj;
                           StringBuilder var84 = new StringBuilder();
                           EnumChatFormatting var98 = EnumChatFormatting.GRAY;
                           StringBuilder var85 = var84.append(var98);
                           EnumChatFormatting var99 = EnumChatFormatting.BOLD;
                           StringBuilder var86 = var85.append(var99);
                           String var100 = grsebopepn(m2371(), var166);
                           String var88 = var86.append(var100).toString();
                           float var103 = this.width;
                           IFontRenderer var127 = this.fontRendererObj;
                           String var145 = grsebopepn(m2372(), var166);
                           float var128 = var127.getStringWidth(var145);
                           float var104 = var103 - var128;
                           int var106 = (int)(var104 / 2.0F);
                           byte var146 = -1;
                           this.drawString(var75, var88, var106, var18, var146);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1353677600) {
                              break label219;
                           }

                           var166 = 1002988327;
                           IFontRenderer var77 = this.fontRendererObj;
                           float var109 = this.width;
                           IFontRenderer var132 = this.fontRendererObj;
                           float var133 = var132.getStringWidth(var16);
                           float var110 = var109 - var133;
                           int var112 = (int)(var110 / 2.0F);
                           int var150 = this.fontRendererObj.FONT_HEIGHT;
                           int var136 = var18 + var150;
                           byte var151 = -1;
                           this.drawString(var77, var16, var112, var136, var151);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -566027975) {
                              var166 = 1734904305;
                              IFontRenderer var79 = this.fontRendererObj;
                              float var115 = this.width;
                              IFontRenderer var138 = this.fontRendererObj;
                              float var139 = var138.getStringWidth(var17);
                              float var116 = var115 - var139;
                              int var118 = (int)(var116 / 2.0F);
                              int var155 = this.fontRendererObj.FONT_HEIGHT;
                              byte var11 = 2;
                              int var156 = var155 * var11;
                              int var142 = var18 + var156;
                              byte var157 = -1;
                              this.drawString(var79, var17, var118, var142, var157);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 994332555) {
                                 var166 = 370765353;
                                 super.drawScreen(var1, var2, var3);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1328844472) {
                                    return;
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1328844472) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1077549579);

                                 throw new RuntimeException("double");
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 994332555) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1081926731);

                              throw new IOException("double");
                           }
                           break label186;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1342090672) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (172975210 ^ var166)) {
                        int var10000 = 1894175017 ^ var166;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1655091445 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (944773951 ^ var166)) {
                           var10000 = 95314292 ^ var166;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 303689363 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (787535978 ^ var166)) {
                              var10000 = 1377827263 ^ var166;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -2102552933) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (705898768 ^ var166)) {
                     int var179 = 2017738786 ^ var166;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 1931865608 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (81562804 ^ var166)) {
                        var179 = 2085484406 ^ var166;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 832553641) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (871971618 ^ var166)) {
                  int var177 = 1774620925 ^ var166;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -566027975 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1294171878 ^ var166)) {
                     var177 = 47594847 ^ var166;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -559822272) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (155169343 ^ var166)) {
               int var175 = 1954108915 ^ var166;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 1203856073 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (2065914539 ^ var166)) {
                  var175 = 99838397 ^ var166;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1971995209) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1506320122 ^ var166)) {
            int var173 = 840960601 ^ var166;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 1353677600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (644175560 ^ var166)) {
               var173 = 1609764836 ^ var166;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   static {
      f2354[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2354[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-8482442795815142052L).nextInt();
      f2351 = -11026190 ^ var3;
   }

   public static String grsebopepn(byte[] var0, int var1) {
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
      String var29 = f2353;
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

   private static byte[] m2369() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 0};
   }

   private static byte[] m2370() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 4};
   }

   private static byte[] m2371() {
      return new byte[]{0, 0, 0, 19, 0, 0, 0, 11};
   }

   private static byte[] m2372() {
      return new byte[]{0, 0, 0, 19, 0, 0, 0, 30};
   }

   private static byte[] m2373() {
      return new byte[]{0, 0, 0, 13, 0, 0, 0, 49};
   }

   private static byte[] m2374() {
      return new byte[]{0, 0, 0, 10, 0, 0, 0, 62};
   }

   private static byte[] m2375() {
      return new byte[]{0, 0, 0, 9, 0, 0, 0, 72};
   }

   private static byte[] m2376() {
      return new byte[]{0, 0, 0, 3, 0, 0, 0, 81};
   }

   private static byte[] m2377() {
      return new byte[]{
         49,
         112,
         54,
         83,
         49,
         84,
         55,
         90,
         49,
         114,
         54,
         65,
         54,
         86,
         54,
         80,
         50,
         81,
         49,
         69,
         54,
         64,
         49,
         96,
         57,
         87,
         48,
         75,
         55,
         67,
         48,
         88,
         54,
         86,
         50,
         94,
         57,
         23,
         48,
         121,
         49,
         88,
         57,
         84,
         48,
         86,
         55,
         66,
         48,
         92,
         54,
         88,
         50,
         68,
         57,
         94,
         48,
         95,
         49,
         88,
         49,
         96,
         57,
         87,
         48,
         75,
         55,
         67,
         48,
         88,
         54,
         86,
         50,
         94,
         57,
         23,
         48,
         121,
         49,
         88,
         57,
         84,
         48,
         86,
         55,
         66,
         48,
         92,
         54,
         88,
         50,
         68,
         57,
         94,
         48,
         95,
         49,
         88,
         49,
         102,
         54,
         90,
         49,
         88,
         57,
         127,
         53,
         115,
         49,
         96,
         54,
         19,
         49,
         107,
         57,
         87,
         53,
         82,
         49,
         95,
         54,
         65,
         49,
         87,
         49,
         100,
         55,
         82,
         54,
         93,
         51,
         86,
         52,
         80,
         54,
         68,
         55,
         83,
         49,
         87,
         51,
         14,
         49,
         22,
         51,
         111,
         52,
         80,
         56,
         70,
         54,
         64,
         54,
         90,
         57,
         91,
         53,
         86,
         52,
         12,
         51,
         22,
         51,
         25,
         52,
         24,
         56,
         20
      };
   }

   private static int m2378(int var0, int var1) {
      return var0 ^ var1;
   }

   class SlotList extends GuiSlot {
      private static int f2472;
      private transient int f2473;
      private static String[] f2474 = new String[15];

      public SlotList(Minecraft var2, int var3, int var4, int var5, int var6, int var7) {
         int var21 = 1238667879;
         int var17 = var5 + 30;
         super(var2, var3, var4, var17, var6, 18);

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
               case 33881796:
               case 252416627:
                  this.f2473 = 1683417109 ^ f2472;
                  return;
               case 90103169:
                  break;
               case 1031054309:
               default:
                  throw new IllegalAccessException();
            }
         }
      }

      @Override
      protected int getSize() {
         int var5 = 729746839;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1543007417) {
            return C313.values().length;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1543007417) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 907827399
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1599125433
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1955884219
            );

            throw new RuntimeException();
         }
      }

      @Override
      protected void elementClicked(int var1, boolean var2, int var3, int var4) {
         int var18 = 1991949730;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1244271341) {
            var18 = 1352134255;
            C313[] var5 = C313.values();
            int var7 = var5[var1].getVersion().getVersion();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -2067827846) {
               var18 = 1369908859;
               C28 var11 = C28.getInstance();
               var11.setVersion(var7);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1925631014) {
                  var18 = 1949458839;
                  C142 var13 = C28.getInstance().asyncSlider;
                  var13.setVersion(var7);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1584198469) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1897357317) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1667050932
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1584198469
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 293211777
                     );

                     throw new IllegalAccessException();
                  }
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1925631014) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1539263732);

                  throw new IOException("double");
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -2067827846) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1424905622);

               throw new RuntimeException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1244271341) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1859103449);

            throw new IOException("double");
         }
      }

      @Override
      protected boolean isSelected(int var1) {
         int var5 = 687036928;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1201328129) {
            return false;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 574314867) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1958114841
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1201328129
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1286031915
            );

            throw new RuntimeException();
         }
      }

      @Override
      protected void drawBackground() {
         int var5 = 1716493380;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 847045155) {
            var5 = 1544848603;
            C388.this.drawDefaultBackground();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -526113062) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1185260599) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1897569766 ^ var5)) {
               int var10000 = 734079177 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -526113062 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1568217685 ^ var5)) {
                  var10000 = 1413611709 ^ var5;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 847045155 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (517428232 ^ var5)) {
                     var10000 = 874444458 ^ var5;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      @Override
      protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
         int var84;
         label159: {
            label177: {
               label157: {
                  var84 = 905277064;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == -1347718079) {
                     var84 = 1824815454;
                     C388 var12 = C388.this;
                     IFontRenderer var18 = this.mc.fontRendererObj;
                     StringBuilder var9 = new StringBuilder();
                     int var32 = C28.getInstance().getVersion();
                     C313[] var10 = C313.values();
                     int var58 = var10[var1].getVersion().getVersion();
                     String var36;
                     if (var32 != var58) {
                        label143:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var84)) {
                              case 45926370:
                                 var84 = 272283060;
                              case 859680225:
                                 var36 = EnumChatFormatting.GRAY.toString();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != -2116702816) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != -2116702816) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != (527678527 ^ var84));

                                    int var98 = 1948980172 ^ var84;
                                    throw new RuntimeException("double");
                                 }

                                 var84 ^= 1188113020;
                                 break label143;
                              case 1649732377:
                                 break;
                              case 1733555762:
                              default:
                                 break label157;
                           }
                        }
                     } else {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != 1713621747) {
                           break label177;
                        }

                        var84 = 1310721404;
                        StringBuilder var33 = new StringBuilder();
                        String var60 = EnumChatFormatting.GREEN.toString();
                        StringBuilder var34 = var33.append(var60);
                        EnumChatFormatting var61 = EnumChatFormatting.BOLD;
                        var36 = var34.append(var61).toString();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != 1895836642) {
                           break label159;
                        }

                        label152:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var84)) {
                              case 123618432:
                                 var84 = 1488504788;
                                 break label152;
                              case 856646396:
                                 break;
                              case 1460471085:
                                 break label152;
                              case 2092839624:
                              default:
                                 break label159;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var84) != 199646098) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var82) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var84)) {
                              case -976863582:
                                 var84 = 454415271 ^ var84;
                                 break;
                              case 805545082:
                                 var84 = m2566(var84, 95248636);
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != 493396890) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != 493396890) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != (61118768 ^ var84));

                              int var10000 = 955654457 ^ var84;
                              throw new IllegalAccessException("double");
                           }

                           var84 = 356944827 ^ var84;
                        }
                     }

                     StringBuilder var22 = var9.append(var36);
                     C313[] var37 = C313.values();
                     String var42 = C313.getProtocolById(var37[var1].getVersion().getVersion()).getName();
                     String var24 = var22.append(var42).toString();
                     int var44 = this.width;
                     byte var63 = (byte)(1458282442 ^ var84);
                     int var45 = var44 / var63;
                     byte var73 = (byte)(1458282442 ^ var84);
                     int var65 = var3 + var73;
                     byte var74 = (byte)(-1458282441 ^ var84);
                     var12.drawCenteredString(var18, var24, var45, var65, var74);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != -1218642366) {
                        break label157;
                     }

                     var84 = 1903547764 ^ var84;
                     GlStateManager.pushMatrix();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == 1022514657) {
                        var84 = 735814496 ^ var84;
                        GlStateManager.scale(0.5, 0.5, 0.5);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == 1647267552) {
                           var84 = 216687491 ^ var84;
                           C388 var16 = C388.this;
                           IFontRenderer var21 = this.mc.fontRendererObj;
                           StringBuilder var27 = new StringBuilder();
                           String var46 = mqxdniubno(m2565(), m2564(), var84);
                           StringBuilder var28 = var27.append(var46);
                           C313[] var47 = C313.values();
                           int var52 = C313.getProtocolById(var47[var1].getVersion().getVersion()).getVersion();
                           String var30 = var28.append(var52).toString();
                           int var54 = this.width;
                           byte var75 = (byte)(11504221 ^ var84);
                           int var70 = var3 + var75;
                           byte var76 = (byte)(11504221 ^ var84);
                           int var71 = var70 * var76;
                           byte var77 = (byte)(11504203 ^ var84);
                           int var72 = var71 + var77;
                           byte var78 = (byte)(-11504224 ^ var84);
                           var16.drawCenteredString(var21, var30, var54, var72, var78);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == 92033784) {
                              var84 = 2035501230 ^ var84;
                              GlStateManager.popMatrix();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == -807004277) {
                                 int var96 = 1850616920 ^ var84;
                                 return;
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != -807004277) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != (1673599795 ^ var84));

                              int var95 = 1583660869 ^ var84;
                              throw new IOException("double");
                           }
                           break label159;
                        }
                        break label177;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != 1022514657) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == (921723161 ^ var84)) {
                        int var87 = 267039113 ^ var84;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == -1347718079 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == (344491930 ^ var84)) {
                           var87 = 720879430 ^ var84;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != -1218642366) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != (1340053120 ^ var84));

               int var97 = 1786210925 ^ var84;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != 1647267552) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == (1894885346 ^ var84)) {
                  int var89 = 558462045 ^ var84;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == -976863582 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == (1303571770 ^ var84)) {
                     var89 = 1651898592 ^ var84;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == 1713621747 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == (1253491420 ^ var84)) {
                        var89 = 1292477314 ^ var84;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) != 92033784) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == (1827376873 ^ var84)) {
               int var92 = 218906052 ^ var84;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == 805545082 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == (1179697273 ^ var84)) {
                  var92 = 414752816 ^ var84;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == 1895836642 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var84) == (339635479 ^ var84)) {
                     var92 = 375350792 ^ var84;
                     throw new IOException();
                  }
               }
            }
         }
      }

      static {
         f2474[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2474[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2474[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
         f2474[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
         f2474[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
         f2474[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
         f2474[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
         f2474[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f2474[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f2474[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f2474[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
         f2474[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
         f2474[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
         f2474[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2474[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
         int var3 = new Random(7437632758206562861L).nextInt();
         f2472 = -1428333954 ^ var3;
      }

      public static String mqxdniubno(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m2564() {
         return new byte[]{
            55,
            69,
            88,
            104,
            61,
            109,
            124,
            118,
            95,
            117,
            16,
            44,
            41,
            74,
            21,
            38,
            118,
            62,
            33,
            9,
            109,
            117,
            75,
            38,
            66,
            96,
            79,
            122,
            83,
            23,
            24,
            79,
            30,
            82,
            116,
            6,
            83,
            13,
            11,
            97,
            53,
            23,
            31,
            121,
            5,
            22,
            115,
            48,
            73,
            40,
            35,
            112,
            126,
            56,
            85,
            34,
            25,
            28,
            96,
            51,
            106,
            66,
            111,
            81,
            74,
            2,
            36,
            23,
            73,
            67,
            19,
            80,
            101,
            68,
            120,
            28,
            29,
            20,
            37,
            3,
            7,
            123,
            34,
            39,
            103,
            46,
            65,
            8,
            57,
            92,
            7,
            2,
            77,
            121,
            84,
            16,
            46,
            57,
            91,
            56,
            82,
            115,
            123,
            12,
            37,
            79,
            2,
            68,
            7
         };
      }

      private static byte[] m2565() {
         return new byte[]{-8, -117, 109, 8, 9, 9, 78, 11, 110, 126, 37, 60};
      }

      private static int m2566(int var0, int var1) {
         return var1 ^ var0;
      }
   }
}
