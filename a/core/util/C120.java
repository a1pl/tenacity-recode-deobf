package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C120 {
   private static final Minecraft f681;
   private static int f682;
   private transient int f683;
   private static byte[] f684 = m492();
   private static String[] f685 = new String[15];

   private C120() {
      int var4 = 1161297660;
      this.f683 = 110393684 ^ f682;
      var4 = m493(var4, 741997597);
      int var10000 = 657852354 ^ var4;
   }

   public static C120.AimResult searchRotation(
      ItemStack var0, BlockPos var1, Vec3 var2, double var3, float var5, float var6, boolean var7, boolean var8, int var9
   ) {
      int var422;
      label1606: {
         label1605: {
            label1604: {
               label1603: {
                  label1746: {
                     label1601: {
                        label1600: {
                           label1599: {
                              label1598: {
                                 label1768: {
                                    label1595: {
                                       label1748: {
                                          label1749: {
                                             label1592: {
                                                label1769: {
                                                   label1589: {
                                                      label1588: {
                                                         label1587: {
                                                            label1586: {
                                                               label1585: {
                                                                  label1584: {
                                                                     label1583: {
                                                                        label1582: {
                                                                           label1581: {
                                                                              label1580: {
                                                                                 label1579: {
                                                                                    label1752: {
                                                                                       label1577: {
                                                                                          label1576: {
                                                                                             label1653: {
                                                                                                var422 = 1688868795;
                                                                                                label1435:
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 626048475) {
                                                                                                   var422 = 1795706949;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1480753707) {
                                                                                                      break label1653;
                                                                                                   }

                                                                                                   var422 = 1025069170;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -389381231) {
                                                                                                      break label1576;
                                                                                                   }

                                                                                                   var422 = 1888838593;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -2069160437
                                                                                                      )
                                                                                                    {
                                                                                                      break label1653;
                                                                                                   }

                                                                                                   var422 = 1826318853;
                                                                                                   int var27 = (int)Math.round(5.0);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1725648939) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 1725648939
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 871276180
                                                                                                      );

                                                                                                      throw new IOException("double");
                                                                                                   }

                                                                                                   var422 = 22319562;
                                                                                                   double var55 = var2.yCoord;
                                                                                                   int var179 = var1.getY();
                                                                                                   byte var13 = 1;
                                                                                                   double var181 = var179 + var13;
                                                                                                   double var59 = Math.abs(var55 - var181);
                                                                                                   double var184 = var2.yCoord;
                                                                                                   double var287 = var1.getY();
                                                                                                   double var188 = Math.abs(var184 - var287);
                                                                                                   byte var62;
                                                                                                   if (var59 < var188) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != 178556496) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != 178556496
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 1533484536
                                                                                                         );

                                                                                                         throw new IllegalAccessException("double");
                                                                                                      }

                                                                                                      var422 = 549440710;
                                                                                                      var62 = 1;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != 100558385) {
                                                                                                         break label1584;
                                                                                                      }

                                                                                                      label1569:
                                                                                                      while (true) {
                                                                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)) {
                                                                                                            case 142576723:
                                                                                                            default:
                                                                                                               break label1606;
                                                                                                            case 259243008:
                                                                                                               var422 = 1449354543;
                                                                                                            case 729344785:
                                                                                                               break label1569;
                                                                                                            case 2061319201:
                                                                                                         }
                                                                                                      }

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                            != 123781736) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new IOException();
                                                                                                      } catch (IOException var411) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var422)) {
                                                                                                            case -1290065542:
                                                                                                               var422 = m493(var422, 1738632321);
                                                                                                               break;
                                                                                                            case -855681606:
                                                                                                               var422 = m493(var422, 1750983449);
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new IllegalAccessException("Error in hash");
                                                                                                         }
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -1911534223) {
                                                                                                         break label1586;
                                                                                                      }

                                                                                                      var422 = m493(var422, 1251349268);
                                                                                                   } else {
                                                                                                      label1562:
                                                                                                      while (true) {
                                                                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)) {
                                                                                                            case 20924921:
                                                                                                               var422 = 1958664134;
                                                                                                            case 1671597922:
                                                                                                               break label1562;
                                                                                                            case 1689843563:
                                                                                                               break;
                                                                                                            case 1744465595:
                                                                                                            default:
                                                                                                               break label1577;
                                                                                                         }
                                                                                                      }

                                                                                                      var62 = (byte)(1958664134 ^ var422);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -1510556109) {
                                                                                                         break label1752;
                                                                                                      }

                                                                                                      var422 = 267046268 ^ var422;
                                                                                                   }

                                                                                                   byte var28 = var62;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -626993709) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -626993709
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != (1245507831 ^ var422)
                                                                                                      );

                                                                                                      int var562 = 1597396720 ^ var422;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }

                                                                                                   var422 = 1131698110 ^ var422;
                                                                                                   double var64 = var2.zCoord;
                                                                                                   int var191 = var1.getZ();
                                                                                                   byte var235 = (byte)(941640965 ^ var422);
                                                                                                   double var193 = var191 + var235;
                                                                                                   double var68 = Math.abs(var64 - var193);
                                                                                                   double var196 = var2.zCoord;
                                                                                                   double var291 = var1.getZ();
                                                                                                   double var200 = Math.abs(var196 - var291);
                                                                                                   byte var159;
                                                                                                   double var574;
                                                                                                   if ((
                                                                                                         (var574 = var68 - var200) == 0.0
                                                                                                            ? 0
                                                                                                            : (var574 < 0.0 ? -1 : 1)
                                                                                                      )
                                                                                                      < (941640964 ^ var422)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -1056806879) {
                                                                                                         break label1576;
                                                                                                      }

                                                                                                      var422 = 1752270615 ^ var422;
                                                                                                      var159 = (byte)(1347537426 ^ var422);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -2104602470) {
                                                                                                         break label1581;
                                                                                                      }

                                                                                                      var422 = 686676275 ^ var422;

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                            != 166469042) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new IllegalAccessException();
                                                                                                      } catch (IllegalAccessException var410) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var422)) {
                                                                                                            case -1462345405:
                                                                                                               var422 = 1123519791 ^ var422;
                                                                                                               break;
                                                                                                            case -975136509:
                                                                                                               var422 = m493(var422, 1330729511);
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new IllegalAccessException("Error in hash");
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -1083570119) {
                                                                                                            while (true) {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != -1083570119
                                                                                                               ) {
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  == (1650996581 ^ var422)) {
                                                                                                                  int var10000 = 846832153 ^ var422;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                        == 50864625
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var422
                                                                                                                        )
                                                                                                                        == (692297827 ^ var422)) {
                                                                                                                     var10000 = 585233859 ^ var422;
                                                                                                                     throw new IllegalAccessException("double");
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }

                                                                                                      label1387:
                                                                                                      while (true) {
                                                                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)) {
                                                                                                            case 207329808:
                                                                                                               var422 ^= 628395744;
                                                                                                               break label1387;
                                                                                                            case 500551183:
                                                                                                               break;
                                                                                                            case 1101058522:
                                                                                                            default:
                                                                                                               break label1586;
                                                                                                            case 1290098889:
                                                                                                               break label1387;
                                                                                                         }
                                                                                                      }
                                                                                                   } else {
                                                                                                      label1552:
                                                                                                      while (true) {
                                                                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)) {
                                                                                                            case 73854640:
                                                                                                               break;
                                                                                                            case 213822743:
                                                                                                               var422 ^= 63430065;
                                                                                                               break label1552;
                                                                                                            case 1091543115:
                                                                                                            default:
                                                                                                               break label1579;
                                                                                                            case 1485017390:
                                                                                                               break label1552;
                                                                                                         }
                                                                                                      }

                                                                                                      var159 = (byte)(1005031605 ^ var422);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -549681751) {
                                                                                                         break label1580;
                                                                                                      }

                                                                                                      var422 = 696147794 ^ var422;
                                                                                                   }

                                                                                                   byte var29 = var159;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1798406344
                                                                                                      )
                                                                                                    {
                                                                                                      while (true) {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 1738476600
                                                                                                         ) {
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            == (1723537567 ^ var422)) {
                                                                                                            int var553 = 1501922705 ^ var422;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  == -1798406344
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  == (1160147119 ^ var422)) {
                                                                                                               var553 = 1139389416 ^ var422;
                                                                                                               throw new IOException("double");
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   var422 = 1824738087 ^ var422;
                                                                                                   double var72 = var2.xCoord;
                                                                                                   int var203 = var1.getX();
                                                                                                   byte var236 = (byte)(2119861441 ^ var422);
                                                                                                   double var205 = var203 + var236;
                                                                                                   double var76 = Math.abs(var72 - var205);
                                                                                                   double var208 = var2.xCoord;
                                                                                                   double var295 = var1.getX();
                                                                                                   double var212 = Math.abs(var208 - var295);
                                                                                                   byte var160;
                                                                                                   double var575;
                                                                                                   if ((
                                                                                                         (var575 = var76 - var212) == 0.0
                                                                                                            ? 0
                                                                                                            : (var575 < 0.0 ? -1 : 1)
                                                                                                      )
                                                                                                      < (2119861440 ^ var422)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -220977661) {
                                                                                                         break label1752;
                                                                                                      }

                                                                                                      var422 = 1489931983 ^ var422;
                                                                                                      var160 = (byte)(647236110 ^ var422);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != 882921593) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != 882921593
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != (619441474 ^ var422)
                                                                                                         );

                                                                                                         int var460 = 1004900273 ^ var422;
                                                                                                         throw new RuntimeException("double");
                                                                                                      }

                                                                                                      var422 = m493(var422, 1693054793);

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                            != 13916362) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new IOException();
                                                                                                      } catch (IOException var409) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var422)) {
                                                                                                            case -604830685:
                                                                                                               var422 = m493(var422, 1132374922);
                                                                                                               break;
                                                                                                            case 334490162:
                                                                                                               var422 = 2055026248 ^ var422;
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new RuntimeException("Error in hash");
                                                                                                         }
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -1073325967) {
                                                                                                         break label1599;
                                                                                                      }

                                                                                                      var422 = 308556563 ^ var422;
                                                                                                   } else {
                                                                                                      var422 = m493(var422, 1357064990);
                                                                                                      var160 = (byte)(783921118 ^ var422);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != 1976401649) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != 1976401649
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != (668187109 ^ var422)
                                                                                                         );

                                                                                                         int var552 = 1913491581 ^ var422;
                                                                                                         throw new IOException("double");
                                                                                                      }

                                                                                                      var422 = 81614787 ^ var422;
                                                                                                   }

                                                                                                   byte var30 = var160;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1395114217) {
                                                                                                      break label1581;
                                                                                                   }

                                                                                                   var422 = 1516749476 ^ var422;
                                                                                                   double var31 = var1.getX();
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -2145790517
                                                                                                      )
                                                                                                    {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -2145790517
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != (161684550 ^ var422)
                                                                                                      );

                                                                                                      int var547 = 604032189 ^ var422;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }

                                                                                                   var422 = 1431044897 ^ var422;
                                                                                                   double var33 = var1.getY();
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 712625345) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 712625345
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != (959946844 ^ var422)
                                                                                                      );

                                                                                                      int var546 = 416919547 ^ var422;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }

                                                                                                   var422 = 1474049077 ^ var422;
                                                                                                   double var35 = var1.getZ();
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1801949845
                                                                                                      )
                                                                                                    {
                                                                                                      break label1582;
                                                                                                   }

                                                                                                   var422 = 2014302023 ^ var422;
                                                                                                   byte var237 = (byte)(178045675 ^ var422);
                                                                                                   int var215 = var27 + var237;
                                                                                                   byte var297 = (byte)(178045675 ^ var422);
                                                                                                   int var239 = var27 + var297;
                                                                                                   int var216 = var215 * var239;
                                                                                                   byte var240 = (byte)(178045673 ^ var422);
                                                                                                   int var217 = var216 * var240;
                                                                                                   byte var241 = (byte)(178045675 ^ var422);
                                                                                                   int var218 = var217 + var241;
                                                                                                   ArrayList var91 = new ArrayList(var218);
                                                                                                   ArrayList var37 = var91;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1424365392) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 1424365392
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != (1276224012 ^ var422)
                                                                                                      );

                                                                                                      int var542 = 1004728007 ^ var422;
                                                                                                      throw new IllegalAccessException("double");
                                                                                                   }

                                                                                                   var422 = 714573350 ^ var422;
                                                                                                   C120.Candidate var161 = new C120.Candidate(0.0, var5, var6);
                                                                                                   var91.add(var161);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 5908065) {
                                                                                                      break label1583;
                                                                                                   }

                                                                                                   var422 = 362338221 ^ var422;
                                                                                                   int var38 = (byte)(898863969 ^ var422);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1399022839
                                                                                                      )
                                                                                                    {
                                                                                                      break label1584;
                                                                                                   }

                                                                                                   var422 = 1855899789 ^ var422;

                                                                                                   while (var38 <= var27) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -664084638) {
                                                                                                         break label1585;
                                                                                                      }

                                                                                                      var422 = 1995559354 ^ var422;
                                                                                                      double var127 = var38;
                                                                                                      double var129 = var127 * 0.2;
                                                                                                      double var227 = m490(
                                                                                                         -0.020000000000000004, 0.020000000000000004
                                                                                                      );
                                                                                                      double var397 = m489(var129 + var227);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != 1877234353) {
                                                                                                         break label1746;
                                                                                                      }

                                                                                                      var422 = 2113429809 ^ var422;
                                                                                                      int var399 = (byte)(1342499687 ^ var422);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -2144904390) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != -2144904390
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != (727713375 ^ var422)
                                                                                                         );

                                                                                                         int var475 = 1312295116 ^ var422;
                                                                                                         throw new IllegalAccessException("double");
                                                                                                      }

                                                                                                      for (var422 = 1950728014 ^ var422;
                                                                                                         var399 <= var27;
                                                                                                         var422 = 168682555 ^ var422
                                                                                                      ) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != 571121993) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != 571121993
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != (281981835 ^ var422)
                                                                                                            );

                                                                                                            int var471 = 1833682982 ^ var422;
                                                                                                            throw new IllegalAccessException("double");
                                                                                                         }

                                                                                                         var422 = 1670197310 ^ var422;
                                                                                                         double var138 = var399;
                                                                                                         double var140 = var138 * 0.2;
                                                                                                         double var233 = m490(
                                                                                                            -0.020000000000000004, 0.020000000000000004
                                                                                                         );
                                                                                                         double var400 = m489(var140 + var233);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != 1046683834) {
                                                                                                            break label1580;
                                                                                                         }

                                                                                                         var422 ^= 826898771;
                                                                                                         if (var8 != (1988435268 ^ var422)) {
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -1272387037) {
                                                                                                               break label1577;
                                                                                                            }

                                                                                                            var422 ^= 1405690943;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 711052249) {
                                                                                                               break label1580;
                                                                                                            }

                                                                                                            var422 ^= 1392333967;
                                                                                                            Vec3 var173 = new Vec3;
                                                                                                            double var247 = var31 + var400;
                                                                                                            double var328;
                                                                                                            if (var28 != (2008116724 ^ var422)) {
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != -1114935389) {
                                                                                                                  break label1589;
                                                                                                               }

                                                                                                               var422 = 1049205477 ^ var422;
                                                                                                               double var326 = var33 + 1.0;
                                                                                                               var328 = var326 - 0.05;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != 1237825674) {
                                                                                                                  break label1586;
                                                                                                               }

                                                                                                               var422 = m493(var422, 1038170848);

                                                                                                               try {
                                                                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                                     != 40209371) {
                                                                                                                     throw null;
                                                                                                                  }

                                                                                                                  throw new IOException();
                                                                                                               } catch (IOException var408) {
                                                                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                     var422
                                                                                                                  )) {
                                                                                                                     case -2145439823:
                                                                                                                        var422 = m493(var422, 1769523080);
                                                                                                                        break;
                                                                                                                     case -1496420469:
                                                                                                                        var422 = 765652879 ^ var422;
                                                                                                                        break;
                                                                                                                     default:
                                                                                                                        throw new IOException("Error in hash");
                                                                                                                  }
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != -874966030) {
                                                                                                                  break label1599;
                                                                                                               }

                                                                                                               label1356:
                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var422
                                                                                                                  )) {
                                                                                                                     case 224316335:
                                                                                                                        var422 ^= 1048519134;
                                                                                                                     case 473007530:
                                                                                                                        break label1356;
                                                                                                                     case 689618639:
                                                                                                                        break;
                                                                                                                     case 1298967364:
                                                                                                                     default:
                                                                                                                        break label1592;
                                                                                                                  }
                                                                                                               }
                                                                                                            } else {
                                                                                                               var422 ^= 1233161454;
                                                                                                               var328 = var33 + 0.05;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != -242284335) {
                                                                                                                  break label1598;
                                                                                                               }

                                                                                                               var422 = 1496703674 ^ var422;
                                                                                                            }

                                                                                                            double var367 = var35 + var397;
                                                                                                            var173.<init>(var247, var328, var367);
                                                                                                            C36.Rotation var43 = C36.lookAt(var2, var173);
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 941628675) {
                                                                                                               break label1604;
                                                                                                            }

                                                                                                            var422 = 446557226 ^ var422;
                                                                                                            C120.Candidate var174 = new C120.Candidate;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -321946541) {
                                                                                                               break label1601;
                                                                                                            }

                                                                                                            var422 = 1983951559 ^ var422;
                                                                                                            float var250 = var43.getYaw();
                                                                                                            float var253 = Math.abs(
                                                                                                               MathHelper.wrapAngleTo180_float(var250 - var5)
                                                                                                            );
                                                                                                            float var306 = var43.getPitch();
                                                                                                            float var308 = Math.abs(var306 - var6);
                                                                                                            double var255 = var253 + var308;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 1590356584) {
                                                                                                               break label1606;
                                                                                                            }

                                                                                                            var422 = 1838628190 ^ var422;
                                                                                                            float var332 = var43.getYaw();
                                                                                                            float var358 = var43.getPitch();
                                                                                                            var174.<init>(var255, var332, var358);
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 846397595) {
                                                                                                               break label1581;
                                                                                                            }

                                                                                                            var422 = 558822958 ^ var422;
                                                                                                            var37.add(var174);
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 939831786) {
                                                                                                               do {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                        != 939831786
                                                                                                                  ) {
                                                                                                                  }
                                                                                                               } while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != (749214303 ^ var422)
                                                                                                               );

                                                                                                               int var461 = 874638788 ^ var422;
                                                                                                               throw new IOException("double");
                                                                                                            }

                                                                                                            var422 = 60800203 ^ var422;
                                                                                                         } else {
                                                                                                            label1418:
                                                                                                            while (true) {
                                                                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)) {
                                                                                                                  case 94477878:
                                                                                                                     var422 ^= 840578994;
                                                                                                                     break label1418;
                                                                                                                  case 289100778:
                                                                                                                  default:
                                                                                                                     break label1595;
                                                                                                                  case 1887096074:
                                                                                                                     break label1418;
                                                                                                                  case 2025095730:
                                                                                                               }
                                                                                                            }
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != 620320690) {
                                                                                                            break label1748;
                                                                                                         }

                                                                                                         var422 = 787657642 ^ var422;
                                                                                                         Vec3 var175 = new Vec3;
                                                                                                         double var259 = var31 + var400;
                                                                                                         double var337 = var33 + var397;
                                                                                                         double var386;
                                                                                                         if (var29 != (1785567580 ^ var422)) {
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 1399638755) {
                                                                                                               break label1582;
                                                                                                            }

                                                                                                            var422 = 2019591624 ^ var422;
                                                                                                            double var382 = var35 + 1.0;
                                                                                                            var386 = var382 - 0.05;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -1872173920) {
                                                                                                               break label1768;
                                                                                                            }

                                                                                                            var422 = m493(var422, 910811442);

                                                                                                            try {
                                                                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                                  != 105221941) {
                                                                                                                  throw null;
                                                                                                               }

                                                                                                               throw new RuntimeException();
                                                                                                            } catch (RuntimeException var407) {
                                                                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var422)) {
                                                                                                                  case 573041969:
                                                                                                                     var422 = 499003993 ^ var422;
                                                                                                                     break;
                                                                                                                  case 1151398472:
                                                                                                                     var422 = 829346230 ^ var422;
                                                                                                                     break;
                                                                                                                  default:
                                                                                                                     throw new RuntimeException("Error in hash");
                                                                                                               }
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -808026119) {
                                                                                                               while (true) {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                        != -808026119
                                                                                                                  ) {
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     == (1023565813 ^ var422)) {
                                                                                                                     int var464 = 2069392566 ^ var422;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           == -1496420469
                                                                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           == (182514563 ^ var422)) {
                                                                                                                        var464 = 1731887953 ^ var422;
                                                                                                                        throw new IOException("double");
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            }

                                                                                                            var422 = 761522308 ^ var422;
                                                                                                         } else {
                                                                                                            var422 = 840544133 ^ var422;
                                                                                                            var386 = var35 + 0.05;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -1012812086) {
                                                                                                               break label1600;
                                                                                                            }

                                                                                                            var422 = 1290604962 ^ var422;
                                                                                                         }

                                                                                                         var175.<init>(var259, var337, var386);
                                                                                                         C36.Rotation var402 = C36.lookAt(var2, var175);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -1530315816) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != -1530315816
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != (1984828975 ^ var422)
                                                                                                            );

                                                                                                            int var470 = 1004284084 ^ var422;
                                                                                                            throw new RuntimeException("double");
                                                                                                         }

                                                                                                         var422 = 410927074 ^ var422;
                                                                                                         C120.Candidate var176 = new C120.Candidate;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != 1731773640) {
                                                                                                            break label1603;
                                                                                                         }

                                                                                                         var422 = 2072961350 ^ var422;
                                                                                                         float var262 = var402.getYaw();
                                                                                                         float var265 = Math.abs(
                                                                                                            MathHelper.wrapAngleTo180_float(var262 - var5)
                                                                                                         );
                                                                                                         float var311 = var402.getPitch();
                                                                                                         float var313 = Math.abs(var311 - var6);
                                                                                                         double var267 = var265 + var313;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -1152397573) {
                                                                                                            break label1746;
                                                                                                         }

                                                                                                         var422 = 125921371 ^ var422;
                                                                                                         float var341 = var402.getYaw();
                                                                                                         float var360 = var402.getPitch();
                                                                                                         var176.<init>(var267, var341, var360);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -2025550813) {
                                                                                                            break label1588;
                                                                                                         }

                                                                                                         var422 = 596773493 ^ var422;
                                                                                                         var37.add(var176);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -1680547958) {
                                                                                                            break label1653;
                                                                                                         }

                                                                                                         var422 = 1323917325 ^ var422;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -325066784) {
                                                                                                            break label1604;
                                                                                                         }

                                                                                                         var422 = 1726535636 ^ var422;
                                                                                                         Vec3 var177 = new Vec3;
                                                                                                         double var284;
                                                                                                         if (var30 != (2071669800 ^ var422)) {
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -606510781) {
                                                                                                               break label1576;
                                                                                                            }

                                                                                                            var422 ^= 496211170;
                                                                                                            double var272 = var31 + 1.0;
                                                                                                            var284 = var272 - 0.05;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 927319635) {
                                                                                                               break label1595;
                                                                                                            }

                                                                                                            var422 = 1273505533 ^ var422;

                                                                                                            try {
                                                                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                                  != 120659850) {
                                                                                                                  throw null;
                                                                                                               }

                                                                                                               throw new IllegalAccessException();
                                                                                                            } catch (IllegalAccessException var406) {
                                                                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var422)) {
                                                                                                                  case 24821306:
                                                                                                                     var422 = 1638159618 ^ var422;
                                                                                                                     break;
                                                                                                                  case 1745154489:
                                                                                                                     var422 = m493(var422, 210476274);
                                                                                                                     break;
                                                                                                                  default:
                                                                                                                     throw new IllegalAccessException(
                                                                                                                        "Error in hash"
                                                                                                                     );
                                                                                                               }
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 207099433) {
                                                                                                               break label1584;
                                                                                                            }

                                                                                                            var422 = 1315059138 ^ var422;
                                                                                                         } else {
                                                                                                            var422 = 1152817264 ^ var422;
                                                                                                            var284 = var31 + 0.05;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -26369343) {
                                                                                                               break label1581;
                                                                                                            }

                                                                                                            var422 = 1344570207 ^ var422;
                                                                                                         }

                                                                                                         double var348 = var33 + var397;
                                                                                                         double var378 = var35 + var400;
                                                                                                         var177.<init>(var284, var348, var378);
                                                                                                         C36.Rotation var44 = C36.lookAt(var2, var177);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != 2135537723) {
                                                                                                            break label1580;
                                                                                                         }

                                                                                                         var422 = 1544365946 ^ var422;
                                                                                                         C120.Candidate var178 = new C120.Candidate;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -1625259031) {
                                                                                                            break label1768;
                                                                                                         }

                                                                                                         var422 = 1608706840 ^ var422;
                                                                                                         float var275 = var44.getYaw();
                                                                                                         float var278 = Math.abs(
                                                                                                            MathHelper.wrapAngleTo180_float(var275 - var5)
                                                                                                         );
                                                                                                         float var316 = var44.getPitch();
                                                                                                         float var318 = Math.abs(var316 - var6);
                                                                                                         double var280 = var278 + var318;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != 1614273323) {
                                                                                                            break label1605;
                                                                                                         }

                                                                                                         var422 = 123869046 ^ var422;
                                                                                                         float var352 = var44.getYaw();
                                                                                                         float var362 = var44.getPitch();
                                                                                                         var178.<init>(var280, var352, var362);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != 1529307291) {
                                                                                                            break label1749;
                                                                                                         }

                                                                                                         var422 = 1023681635 ^ var422;
                                                                                                         var37.add(var178);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -1291435134) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != -1291435134
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != (783913706 ^ var422)
                                                                                                            );

                                                                                                            int var466 = 275528470 ^ var422;
                                                                                                            throw new RuntimeException("double");
                                                                                                         }

                                                                                                         var422 = 1532302949 ^ var422;
                                                                                                         var399 += 221634068 ^ var422;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != 1773072552) {
                                                                                                            break label1582;
                                                                                                         }

                                                                                                         var422 = m493(var422, 1489270821);

                                                                                                         try {
                                                                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                               != 109339660) {
                                                                                                               throw null;
                                                                                                            }

                                                                                                            throw new RuntimeException();
                                                                                                         } catch (RuntimeException var412) {
                                                                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var422)) {
                                                                                                               case -1349701246:
                                                                                                                  var422 = m493(var422, 2075989538);
                                                                                                                  break;
                                                                                                               case 1535299489:
                                                                                                                  var422 = m493(var422, 87878118);
                                                                                                                  break;
                                                                                                               default:
                                                                                                                  throw new IOException("Error in hash");
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 1919254673) {
                                                                                                               break label1584;
                                                                                                            }
                                                                                                         }
                                                                                                      }

                                                                                                      label1339:
                                                                                                      while (true) {
                                                                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)) {
                                                                                                            case 104773454:
                                                                                                               var422 ^= 1806221549;
                                                                                                               break label1339;
                                                                                                            case 626329444:
                                                                                                            default:
                                                                                                               break label1582;
                                                                                                            case 942256929:
                                                                                                               break label1339;
                                                                                                            case 1056667705:
                                                                                                         }
                                                                                                      }

                                                                                                      var38 += 1340708037 ^ var422;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != 2135729698) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != 2135729698
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != (1650714490 ^ var422)
                                                                                                         );

                                                                                                         int var474 = 892101721 ^ var422;
                                                                                                         throw new IOException("double");
                                                                                                      }

                                                                                                      var422 = 1298112932 ^ var422;

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                            != 42651836) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new IllegalAccessException();
                                                                                                      } catch (IllegalAccessException var419) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var422)) {
                                                                                                            case -2082741118:
                                                                                                               var422 = 1625686460 ^ var422;
                                                                                                               break;
                                                                                                            case 363965184:
                                                                                                               var422 = 841697356 ^ var422;
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new RuntimeException("Error in hash");
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -2064914079) {
                                                                                                            while (true) {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != -2064914079
                                                                                                               ) {
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  == (1768051795 ^ var422)) {
                                                                                                                  int var472 = 32889366 ^ var422;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                        == -1462345405
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var422
                                                                                                                        )
                                                                                                                        == (1184129685 ^ var422)) {
                                                                                                                     var472 = 537390558 ^ var422;
                                                                                                                     throw new IllegalAccessException("double");
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }

                                                                                                         var422 = 1804609216 ^ var422;
                                                                                                      }
                                                                                                   }

                                                                                                   var422 = m493(var422, 1723244394);
                                                                                                   Comparator var163 = (var0x, var1x) -> {
                                                                                                      int var10 = 1173034830;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 794344050
                                                                                                         )
                                                                                                       {
                                                                                                         double var4 = var0x.cost;
                                                                                                         double var7x = var1x.cost;
                                                                                                         return Double.compare(var4, var7x);
                                                                                                      } else {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var10)
                                                                                                                  != 794344050
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10)
                                                                                                                  != 139348203
                                                                                                               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10)
                                                                                                                  != 1984945402
                                                                                                               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10)
                                                                                                                  != 986127211
                                                                                                         );

                                                                                                         throw new RuntimeException();
                                                                                                      }
                                                                                                   };
                                                                                                   Collections.sort(var37, var163);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -304208847) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -304208847
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != (1407313703 ^ var422)
                                                                                                      );

                                                                                                      int var531 = 1333334746 ^ var422;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }

                                                                                                   var422 = 754860896 ^ var422;
                                                                                                   Iterator var396 = var37.iterator();
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1976811728
                                                                                                      )
                                                                                                    {
                                                                                                      break label1579;
                                                                                                   }

                                                                                                   var422 = 1791953909 ^ var422;

                                                                                                   label1534:
                                                                                                   while (var396.hasNext() != (2072677395 ^ var422)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -598450021) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != -598450021
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != (1211943728 ^ var422)
                                                                                                         );

                                                                                                         int var528 = 1544765142 ^ var422;
                                                                                                         throw new RuntimeException("double");
                                                                                                      }

                                                                                                      var422 = 615727877 ^ var422;
                                                                                                      C120.Candidate var39 = (C120.Candidate)var396.next();
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -103909198) {
                                                                                                         break label1585;
                                                                                                      }

                                                                                                      var422 = 251944669 ^ var422;
                                                                                                      float var106 = var39.yaw;
                                                                                                      float var165 = var39.pitch;
                                                                                                      MovingObjectPosition var40 = C46.rayTraceBlock(
                                                                                                         var106, var165, var3
                                                                                                      );
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         != -2115203494) {
                                                                                                         break label1586;
                                                                                                      }

                                                                                                      var422 = 1732918541 ^ var422;
                                                                                                      if (var40 == null) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -1145215439) {
                                                                                                            break label1599;
                                                                                                         }

                                                                                                         var422 = 35902792 ^ var422;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -1432105871) {
                                                                                                            break label1600;
                                                                                                         }

                                                                                                         label1216:
                                                                                                         while (true) {
                                                                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)) {
                                                                                                               case 122920663:
                                                                                                                  var422 ^= 967284745;
                                                                                                                  break label1216;
                                                                                                               case 682583600:
                                                                                                               default:
                                                                                                                  break label1601;
                                                                                                               case 1045359710:
                                                                                                                  break;
                                                                                                               case 1257723392:
                                                                                                                  break label1216;
                                                                                                            }
                                                                                                         }

                                                                                                         try {
                                                                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                               != 152602630) {
                                                                                                               throw null;
                                                                                                            }

                                                                                                            throw new IllegalAccessException();
                                                                                                         } catch (IllegalAccessException var413) {
                                                                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var422)) {
                                                                                                               case 1542573184:
                                                                                                                  var422 = m493(var422, 432485988);
                                                                                                                  break;
                                                                                                               case 1738476600:
                                                                                                                  var422 = m493(var422, 508227187);
                                                                                                                  break;
                                                                                                               default:
                                                                                                                  throw new RuntimeException("Error in hash");
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -1782022240) {
                                                                                                               break label1585;
                                                                                                            }

                                                                                                            var422 = m493(var422, 1764983783);
                                                                                                         }
                                                                                                      } else {
                                                                                                         label1531:
                                                                                                         while (true) {
                                                                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)) {
                                                                                                               case 192408008:
                                                                                                                  var422 ^= 22132043;
                                                                                                                  break label1531;
                                                                                                               case 449645065:
                                                                                                                  break;
                                                                                                               case 1296887390:
                                                                                                               default:
                                                                                                                  break label1587;
                                                                                                               case 1496859094:
                                                                                                                  break label1531;
                                                                                                            }
                                                                                                         }

                                                                                                         EnumFacing var41 = var40.sideHit;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != -1322202007) {
                                                                                                            break label1583;
                                                                                                         }

                                                                                                         var422 = 1037539416 ^ var422;
                                                                                                         BlockPos var42 = var40.getBlockPos();
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            != 1603014312) {
                                                                                                            break label1588;
                                                                                                         }

                                                                                                         var422 = 646642861 ^ var422;
                                                                                                         if (var42.equals(var1) == (763067768 ^ var422)) {
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 1809574849) {
                                                                                                               while (true) {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                        != 1809574849
                                                                                                                  ) {
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     == (916951571 ^ var422)) {
                                                                                                                     int var510 = 1152506876 ^ var422;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           == -1290065542
                                                                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           == (242429791 ^ var422)) {
                                                                                                                        var510 = 1066886129 ^ var422;
                                                                                                                        throw new RuntimeException("double");
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            }

                                                                                                            var422 = 48379377 ^ var422;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 2093630537) {
                                                                                                               break label1584;
                                                                                                            }

                                                                                                            var422 = m493(var422, 1683245059);

                                                                                                            try {
                                                                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                                  != 48069318) {
                                                                                                                  throw null;
                                                                                                               }

                                                                                                               throw new IllegalAccessException();
                                                                                                            } catch (IllegalAccessException var418) {
                                                                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var422)) {
                                                                                                                  case 228578043:
                                                                                                                     var422 = 449611251 ^ var422;
                                                                                                                     break;
                                                                                                                  case 1583875154:
                                                                                                                     var422 = 817004326 ^ var422;
                                                                                                                     break;
                                                                                                                  default:
                                                                                                                     throw new RuntimeException("Error in hash");
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != -604242589) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           != -604242589
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                        != (162329617 ^ var422)
                                                                                                                  );

                                                                                                                  int var509 = 202195274 ^ var422;
                                                                                                                  throw new IOException("double");
                                                                                                               }

                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var422
                                                                                                                  )) {
                                                                                                                     case 209572298:
                                                                                                                        continue label1534;
                                                                                                                     case 256343074:
                                                                                                                        var422 ^= 16118719;
                                                                                                                        continue label1534;
                                                                                                                     case 527402448:
                                                                                                                     default:
                                                                                                                        break label1605;
                                                                                                                     case 1619089348:
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         } else {
                                                                                                            label1523:
                                                                                                            while (true) {
                                                                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)) {
                                                                                                                  case 136277603:
                                                                                                                     var422 ^= 866467845;
                                                                                                                  case 329577001:
                                                                                                                     break label1523;
                                                                                                                  case 385641622:
                                                                                                                     break;
                                                                                                                  case 1910604372:
                                                                                                                  default:
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var422
                                                                                                                              )
                                                                                                                              != 1415056891
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           != (1297377486 ^ var422)
                                                                                                                     );

                                                                                                                     int var478 = 1908127247 ^ var422;
                                                                                                                     throw new RuntimeException("double");
                                                                                                               }
                                                                                                            }

                                                                                                            if (var7 == (517881213 ^ var422)) {
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != -151917592) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           != -151917592
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                        != (1360141410 ^ var422)
                                                                                                                  );

                                                                                                                  int var483 = 2140819219 ^ var422;
                                                                                                                  throw new IllegalAccessException("double");
                                                                                                               }

                                                                                                               var422 ^= 630939679;
                                                                                                               EnumFacing var167 = EnumFacing.DOWN;
                                                                                                               if (var41 == var167) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != -634721519) {
                                                                                                                     break label1598;
                                                                                                                  }

                                                                                                                  var422 = 1038282474 ^ var422;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != 893230144) {
                                                                                                                     break label1587;
                                                                                                                  }

                                                                                                                  var422 = 1404125766 ^ var422;

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var422
                                                                                                                        )
                                                                                                                        != 81535337) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new IllegalAccessException();
                                                                                                                  } catch (IllegalAccessException var417) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var422
                                                                                                                     )) {
                                                                                                                        case -1464365454:
                                                                                                                           var422 = 157252905 ^ var422;
                                                                                                                           break;
                                                                                                                        case -67360534:
                                                                                                                           var422 = 53873146 ^ var422;
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var422
                                                                                                                        )
                                                                                                                        != -498309318) {
                                                                                                                        break label1588;
                                                                                                                     }

                                                                                                                     var422 = 667091188 ^ var422;
                                                                                                                     continue;
                                                                                                                  }
                                                                                                               }

                                                                                                               label1508:
                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var422
                                                                                                                  )) {
                                                                                                                     case 47603624:
                                                                                                                        var422 ^= 1353324559;
                                                                                                                        break label1508;
                                                                                                                     case 412723986:
                                                                                                                     default:
                                                                                                                        break label1435;
                                                                                                                     case 444292179:
                                                                                                                        break label1508;
                                                                                                                     case 656039411:
                                                                                                                  }
                                                                                                               }
                                                                                                            } else {
                                                                                                               label1515:
                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var422
                                                                                                                  )) {
                                                                                                                     case 21895926:
                                                                                                                        break label1515;
                                                                                                                     case 198085116:
                                                                                                                        var422 ^= 1966176272;
                                                                                                                        break label1515;
                                                                                                                     case 898552802:
                                                                                                                        break;
                                                                                                                     case 1979655205:
                                                                                                                     default:
                                                                                                                        break label1589;
                                                                                                                  }
                                                                                                               }
                                                                                                            }

                                                                                                            if (var8 == (1810842989 ^ var422)) {
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != 1601842027) {
                                                                                                                  break label1748;
                                                                                                               }

                                                                                                               var422 ^= 1508571638;
                                                                                                               EnumFacing var168 = EnumFacing.UP;
                                                                                                               if (var41 == var168) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != -1876040487) {
                                                                                                                     break label1595;
                                                                                                                  }

                                                                                                                  var422 = 639681800 ^ var422;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != -1590965096) {
                                                                                                                     break label1768;
                                                                                                                  }

                                                                                                                  var422 = 762211760 ^ var422;

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var422
                                                                                                                        )
                                                                                                                        != 251743816) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new IOException();
                                                                                                                  } catch (IOException var416) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var422
                                                                                                                     )) {
                                                                                                                        case -900161255:
                                                                                                                           var422 = 1907661694 ^ var422;
                                                                                                                           break;
                                                                                                                        case 1675595050:
                                                                                                                           var422 = 75792120 ^ var422;
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var422
                                                                                                                        )
                                                                                                                        != 1207728874) {
                                                                                                                        break label1605;
                                                                                                                     }

                                                                                                                     var422 ^= 863306574;
                                                                                                                     continue;
                                                                                                                  }
                                                                                                               }

                                                                                                               label1499:
                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var422
                                                                                                                  )) {
                                                                                                                     case 15413097:
                                                                                                                        var422 ^= 388344638;
                                                                                                                     case 557246478:
                                                                                                                        break label1499;
                                                                                                                     case 634270820:
                                                                                                                     default:
                                                                                                                        do {
                                                                                                                           while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var422
                                                                                                                                 )
                                                                                                                                 != 363965184
                                                                                                                           ) {
                                                                                                                           }
                                                                                                                        } while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var422
                                                                                                                              )
                                                                                                                              != (1287989010 ^ var422)
                                                                                                                        );

                                                                                                                        int var485 = 1947631636 ^ var422;
                                                                                                                        throw new IOException("double");
                                                                                                                     case 819177507:
                                                                                                                  }
                                                                                                               }
                                                                                                            } else {
                                                                                                               var422 = m493(var422, 1322209992);
                                                                                                            }

                                                                                                            if (var9 >= (622860197 ^ var422)) {
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != 687914281) {
                                                                                                                  break label1580;
                                                                                                               }

                                                                                                               var422 ^= 247015562;
                                                                                                               EnumFacing var169 = EnumFacing.DOWN;
                                                                                                               if (var41 == var169) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     != 1556740473) {
                                                                                                                     break label1435;
                                                                                                                  }

                                                                                                                  var422 = 2076232497 ^ var422;
                                                                                                                  int var122 = var42.getY();
                                                                                                                  if (var122 == var9) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var422
                                                                                                                        )
                                                                                                                        != -2100322062) {
                                                                                                                        break label1769;
                                                                                                                     }

                                                                                                                     var422 = 167092496 ^ var422;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var422
                                                                                                                        )
                                                                                                                        != -849172366) {
                                                                                                                        break label1592;
                                                                                                                     }

                                                                                                                     label1259:
                                                                                                                     while (true) {
                                                                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var422
                                                                                                                        )) {
                                                                                                                           case 230538599:
                                                                                                                              var422 ^= 804299781;
                                                                                                                              break label1259;
                                                                                                                           case 902715455:
                                                                                                                              break;
                                                                                                                           case 994218982:
                                                                                                                           default:
                                                                                                                              break label1749;
                                                                                                                           case 1464344449:
                                                                                                                              break label1259;
                                                                                                                        }
                                                                                                                     }

                                                                                                                     try {
                                                                                                                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           != 89417049) {
                                                                                                                           throw null;
                                                                                                                        }

                                                                                                                        throw new IllegalAccessException();
                                                                                                                     } catch (IllegalAccessException var414) {
                                                                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                           var422
                                                                                                                        )) {
                                                                                                                           case -1293449125:
                                                                                                                              var422 = 1907338320 ^ var422;
                                                                                                                              break;
                                                                                                                           case 474659024:
                                                                                                                              var422 = 75106881 ^ var422;
                                                                                                                              break;
                                                                                                                           default:
                                                                                                                              throw new IllegalAccessException(
                                                                                                                                 "Error in hash"
                                                                                                                              );
                                                                                                                        }

                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           != 1067117272) {
                                                                                                                           break label1603;
                                                                                                                        }

                                                                                                                        var422 = m493(var422, 2088358216);
                                                                                                                        continue;
                                                                                                                     }
                                                                                                                  }

                                                                                                                  var422 = m493(var422, 1022195822);
                                                                                                               } else {
                                                                                                                  var422 = 1194177375 ^ var422;
                                                                                                               }
                                                                                                            } else {
                                                                                                               var422 = m493(var422, 1234475989);
                                                                                                            }

                                                                                                            if (C46.canPlaceBlockOnSide(var0, var42, var41)
                                                                                                               != (1823771760 ^ var422)) {
                                                                                                               int var506 = 1736039627 ^ var422;
                                                                                                               float var299 = var39.yaw;
                                                                                                               float var320 = var39.pitch;
                                                                                                               return new C120.AimResult(
                                                                                                                  var42, var41, var299, var320
                                                                                                               );
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != 1705272195) {
                                                                                                               break label1653;
                                                                                                            }

                                                                                                            var422 = 1399688309 ^ var422;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               != -20447191) {
                                                                                                               break label1769;
                                                                                                            }

                                                                                                            label1141:
                                                                                                            while (true) {
                                                                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)) {
                                                                                                                  case 196366288:
                                                                                                                     var422 ^= 1431437754;
                                                                                                                  case 1144339803:
                                                                                                                     break label1141;
                                                                                                                  case 1764831626:
                                                                                                                  default:
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var422
                                                                                                                              )
                                                                                                                              != -855681606
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           != (1925564908 ^ var422)
                                                                                                                     );

                                                                                                                     int var499 = 144634179 ^ var422;
                                                                                                                     throw new IllegalAccessException("double");
                                                                                                                  case 1966561371:
                                                                                                               }
                                                                                                            }

                                                                                                            try {
                                                                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var422)
                                                                                                                  != 242039273) {
                                                                                                                  throw null;
                                                                                                               }

                                                                                                               throw new RuntimeException();
                                                                                                            } catch (RuntimeException var415) {
                                                                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var422)) {
                                                                                                                  case 50864625:
                                                                                                                     var422 = 539851762 ^ var422;
                                                                                                                     break;
                                                                                                                  case 1415056891:
                                                                                                                     var422 = m493(var422, 1791458931);
                                                                                                                     break;
                                                                                                                  default:
                                                                                                                     throw new IllegalAccessException(
                                                                                                                        "Error in hash"
                                                                                                                     );
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  != 40107616) {
                                                                                                                  while (true) {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var422
                                                                                                                           )
                                                                                                                           != 40107616
                                                                                                                     ) {
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var422
                                                                                                                        )
                                                                                                                        == (483916383 ^ var422)) {
                                                                                                                        int var500 = 1733088103 ^ var422;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var422
                                                                                                                              )
                                                                                                                              == -1293449125
                                                                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var422
                                                                                                                              )
                                                                                                                              == (1447751032 ^ var422)) {
                                                                                                                           var500 = 1502507747 ^ var422;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var422
                                                                                                                                 )
                                                                                                                                 == -1815640088
                                                                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var422
                                                                                                                                 )
                                                                                                                                 == (101118521 ^ var422)) {
                                                                                                                              var500 = 1812528601 ^ var422;
                                                                                                                              throw new IOException("double");
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               var422 = m493(var422, 2076636127);
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   m493(var422, 1777499374);
                                                                                                   return null;
                                                                                                }

                                                                                                while (true) {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 626048475
                                                                                                   ) {
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                      == (17008586 ^ var422)) {
                                                                                                      int var497 = 1788479075 ^ var422;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            == 1556740473
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            == (711204666 ^ var422)) {
                                                                                                         var497 = 1526505907 ^ var422;
                                                                                                         throw new RuntimeException("double");
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             while (true) {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1680547958) {
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                   == (604314146 ^ var422)) {
                                                                                                   int var568 = 747101014 ^ var422;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -2082741118
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         == (506072021 ^ var422)) {
                                                                                                      var568 = 2042973158 ^ var422;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            == 334490162
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                            == (1031797604 ^ var422)) {
                                                                                                         var568 = 1638733745 ^ var422;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               == 1480753707
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                               == (1071514513 ^ var422)) {
                                                                                                            var568 = 388703665 ^ var422;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  == 1705272195
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                  == (1552002366 ^ var422)) {
                                                                                                               var568 = 1939548587 ^ var422;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     == -2069160437
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                                     == (2145105484 ^ var422)) {
                                                                                                                  var568 = 699575508 ^ var422;
                                                                                                                  throw new IOException();
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          while (true) {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -606510781) {
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                == (765308517 ^ var422)) {
                                                                                                int var565 = 1356372079 ^ var422;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1056806879
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                      == (585260979 ^ var422)) {
                                                                                                   var565 = 1457080968 ^ var422;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -389381231
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         == (56165673 ^ var422)) {
                                                                                                      var565 = 1397222709 ^ var422;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1272387037) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != (381243928 ^ var422)
                                                                                       );

                                                                                       int var463 = 2137227189 ^ var422;
                                                                                       throw new RuntimeException("double");
                                                                                    }

                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1510556109) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1034180368 ^ var422)) {
                                                                                          int var563 = 105438874 ^ var422;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -220977661
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                == (1780420634 ^ var422)) {
                                                                                             var563 = 135820969 ^ var422;
                                                                                             throw new IOException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1151398472) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (103853646 ^ var422)) {
                                                                                       int var529 = 499441464 ^ var422;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1976811728
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (693956976 ^ var422)) {
                                                                                          var529 = 1078168931 ^ var422;
                                                                                          throw new IOException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 24821306) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (500671587 ^ var422)) {
                                                                                    int var555 = 65741234 ^ var422;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 711052249
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1533665024 ^ var422)) {
                                                                                       var555 = 285090325 ^ var422;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -549681751
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1657305719 ^ var422)
                                                                                          )
                                                                                        {
                                                                                          var555 = 1307566600 ^ var422;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 2135537723
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                == (406908362 ^ var422)) {
                                                                                             var555 = 808363335 ^ var422;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 1046683834
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                   == (1136708458 ^ var422)) {
                                                                                                var555 = 1685006088 ^ var422;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 1675595050
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                      == (289370692 ^ var422)) {
                                                                                                   var555 = 275394910 ^ var422;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 687914281
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422)
                                                                                                         == (739561287 ^ var422)) {
                                                                                                      var555 = 1281255211 ^ var422;
                                                                                                      throw new RuntimeException("double");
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
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -26369343) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (42732763 ^ var422)) {
                                                                                 int var548 = 842183082 ^ var422;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 1395114217
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (572943610 ^ var422)) {
                                                                                    var548 = 622385272 ^ var422;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -2104602470
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1779424566 ^ var422)) {
                                                                                       var548 = 1597975435 ^ var422;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 846397595
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1024119744 ^ var422)
                                                                                          )
                                                                                        {
                                                                                          var548 = 1209700425 ^ var422;
                                                                                          throw new IOException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1773072552) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1989720034 ^ var422)) {
                                                                              int var543 = 1161117994 ^ var422;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 1399638755
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (589055235 ^ var422)) {
                                                                                 var543 = 986988757 ^ var422;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1801949845
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (2108878973 ^ var422)) {
                                                                                    var543 = 1822504523 ^ var422;
                                                                                    throw new IOException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 5908065) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (916987802 ^ var422)) {
                                                                           int var539 = 1683926156 ^ var422;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1322202007
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (284405349 ^ var422)) {
                                                                              var539 = 1079778343 ^ var422;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 573041969
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1867889627 ^ var422)) {
                                                                                 var539 = 257223958 ^ var422;
                                                                                 throw new IllegalAccessException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 474659024) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (981392280 ^ var422)) {
                                                                        int var532 = 76152102 ^ var422;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 1919254673
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (180809507 ^ var422)) {
                                                                           var532 = 276052605 ^ var422;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 100558385
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1261263578 ^ var422)) {
                                                                              var532 = 420744203 ^ var422;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 207099433
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1560668410 ^ var422)) {
                                                                                 var532 = 1551871817 ^ var422;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1399022839
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1433618770 ^ var422)) {
                                                                                    var532 = 52015863 ^ var422;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 228578043
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1481236156 ^ var422)) {
                                                                                       var532 = 523839922 ^ var422;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 2093630537
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (249192266 ^ var422)) {
                                                                                          var532 = 2017009497 ^ var422;
                                                                                          throw new RuntimeException("double");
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
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1782022240) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1319747638 ^ var422)) {
                                                                     int var525 = 936455507 ^ var422;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -103909198
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (198935574 ^ var422)) {
                                                                        var525 = 1947639339 ^ var422;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -664084638
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1555456291 ^ var422)) {
                                                                           var525 = 1561660753 ^ var422;
                                                                           throw new IOException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1237825674) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1636897067 ^ var422)) {
                                                                  int var521 = 382003184 ^ var422;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1911534223
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (2024458269 ^ var422)) {
                                                                     var521 = 599347970 ^ var422;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -2115203494
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1358094614 ^ var422)) {
                                                                        var521 = 1751790565 ^ var422;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 1745154489
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1977750057 ^ var422)) {
                                                                           var521 = 177248123 ^ var422;
                                                                           throw new IOException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1583875154) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (2100250216 ^ var422)) {
                                                               int var479 = 426802789 ^ var422;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 893230144
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1464657989 ^ var422)) {
                                                                  var479 = 1952528288 ^ var422;
                                                                  throw new RuntimeException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -498309318) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1756354651 ^ var422)) {
                                                            int var512 = 737441153 ^ var422;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -2025550813
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (422448978 ^ var422)) {
                                                               var512 = 395251905 ^ var422;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 1603014312
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1600104551 ^ var422)) {
                                                                  var512 = 426894925 ^ var422;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1114935389) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != (1798189364 ^ var422));

                                                   int var484 = 1085329801 ^ var422;
                                                   throw new RuntimeException("double");
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -20447191) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1536174410 ^ var422)) {
                                                      int var503 = 2081729705 ^ var422;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -2100322062
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1045399409 ^ var422)) {
                                                         var503 = 1045941915 ^ var422;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -975136509
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (770769661 ^ var422)) {
                                                            var503 = 2081127712 ^ var422;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -849172366) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != (78474065 ^ var422));

                                             int var496 = 1280113973 ^ var422;
                                             throw new IllegalAccessException("double");
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1529307291) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != (741525616 ^ var422));

                                          int var493 = 1948812936 ^ var422;
                                          throw new IllegalAccessException("double");
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1601842027) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1680986613 ^ var422)) {
                                             int var491 = 317783312 ^ var422;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 620320690
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1152412737 ^ var422)) {
                                                var491 = 1180990420 ^ var422;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 927319635) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1755087617 ^ var422)) {
                                          int var489 = 826026403 ^ var422;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1876040487
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (293334827 ^ var422)) {
                                             var489 = 1188399635 ^ var422;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1590965096) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (360530177 ^ var422)) {
                                       int var486 = 1552845144 ^ var422;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1872173920
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1807822574 ^ var422)) {
                                          var486 = 756162858 ^ var422;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1625259031
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (2030348703 ^ var422)) {
                                             var486 = 44439705 ^ var422;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -634721519) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1457321802 ^ var422)) {
                                    int var481 = 1588655883 ^ var422;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -242284335
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (66721557 ^ var422)) {
                                       var481 = 177661494 ^ var422;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -874966030) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (838814251 ^ var422)) {
                                 int var518 = 708263987 ^ var422;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1073325967
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (149681827 ^ var422)) {
                                    var518 = 835521672 ^ var422;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1145215439
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (317140329 ^ var422)) {
                                       var518 = 1460559907 ^ var422;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -1012812086) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1123244960 ^ var422)) {
                              int var516 = 1051534060 ^ var422;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1432105871
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1133677159 ^ var422)) {
                                 var516 = 690996438 ^ var422;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -321946541) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != (1529684634 ^ var422));

                     int var515 = 1995827834 ^ var422;
                     throw new RuntimeException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1877234353) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1673067430 ^ var422)) {
                        int var476 = 733396277 ^ var422;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -1152397573 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (951542152 ^ var422)) {
                           var476 = 73109576 ^ var422;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1731773640) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (453264085 ^ var422)) {
                     int var494 = 1754560086 ^ var422;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 1067117272 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (69479087 ^ var422)) {
                        var494 = 1038086121 ^ var422;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != -67360534) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1528804611 ^ var422)) {
                  int var467 = 1729425179 ^ var422;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == -325066784 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (951481480 ^ var422)) {
                     var467 = 1704521282 ^ var422;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 941628675 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (2090692624 ^ var422)) {
                        var467 = 941492717 ^ var422;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1614273323) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1951851228 ^ var422)) {
               int var507 = 2098643249 ^ var422;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == 1207728874 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) == (1310890838 ^ var422)) {
                  var507 = 272617921 ^ var422;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != 1590356584) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var422) != (1521704479 ^ var422));

      int var462 = 1021367246 ^ var422;
      throw new RuntimeException("double");
   }

   private static double m489(double var0) {
      int var15;
      label201: {
         label221: {
            label210: {
               var15 = 89056986;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 712455888) {
                  var15 = 1626294147;
                  if (var0 < 0.0) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 125451291) {
                        break label201;
                     }

                     var15 = 1242163163;
                     double var34 = 0.0;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1347370714) {
                        label163:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                              case 259226417:
                                 var15 = 1538651506;
                                 break label163;
                              case 1261276725:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1921871360) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 2066839968);

                                 throw new RuntimeException("double");
                              case 1759387985:
                                 break;
                              case 2003246063:
                                 break label163;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 28364857) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var17) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                              case -575689838:
                                 var15 = 448611515 ^ var15;
                                 break;
                              case 63754368:
                                 var15 = 1097935833 ^ var15;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 138776138) {
                           break label201;
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                              case 159711386:
                                 break;
                              case 234920317:
                                 int var27 = 1331239945 ^ var15;
                                 return var34;
                              case 914194271:
                                 return var34;
                              case 1233775805:
                              default:
                                 break label201;
                           }
                        }
                     }
                     break label221;
                  }

                  label196:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                        case 7485919:
                           break;
                        case 198179426:
                           var15 = 24658387;
                        case 993727094:
                           break label196;
                        case 2119270353:
                        default:
                           break label210;
                     }
                  }

                  double var33;
                  if (((var33 = var0 - 1.0) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1)) > (24658387 ^ var15)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 197267096) {
                        var15 = 175453412 ^ var15;
                        double var10 = 1.0;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1483450808) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1483450808) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (451729170 ^ var15));

                           int var24 = 419112316 ^ var15;
                           throw new IOException("double");
                        }

                        label174:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                              case 90839063:
                                 var15 ^= 1608226407;
                              case 549321887:
                                 break label174;
                              case 1545756372:
                              default:
                                 break label221;
                              case 1931647143:
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 73403581) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var16) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                              case -1497949566:
                                 var15 = 1270877542 ^ var15;
                                 break;
                              case -313650725:
                                 var15 = 1656695821 ^ var15;
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -122195536) {
                           int var23 = 289883126 ^ var15;
                           return var10;
                        }
                        break label201;
                     }
                  } else {
                     label209: {
                        label188:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                              case 23117005:
                                 var15 ^= 1108333968;
                                 break label188;
                              case 194887177:
                              default:
                                 break label209;
                              case 1349964562:
                                 break label188;
                              case 1578867179:
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 465347098) {
                           int var19 = 1294350723 ^ var15;
                           return var0;
                        }
                        break label210;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -575689838) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1874001882 ^ var15)) {
                     int var20 = 144213075 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 712455888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (508663540 ^ var15)) {
                        var20 = 104396285 ^ var15;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 197267096 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (2002747692 ^ var15)) {
                           var20 = 355351929 ^ var15;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 465347098) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (1784117679 ^ var15));

            int var10000 = 521742375 ^ var15;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1347370714) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1243589228 ^ var15)) {
               int var25 = 1055024434 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1497949566 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1030702475 ^ var15)) {
                  var25 = 1858310471 ^ var15;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 63754368) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (897023551 ^ var15)) {
            int var28 = 159196142 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -122195536 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (526438625 ^ var15)) {
               var28 = 1344996864 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 138776138 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1494688426 ^ var15)) {
                  var28 = 1131115888 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -313650725 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1232414957 ^ var15)) {
                     var28 = 985275579 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 125451291 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1007074506 ^ var15)) {
                        var28 = 461600596 ^ var15;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   private static double m490(double var0, double var2) {
      int var19 = 907934997;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1326454615) {
         double var6 = Math.random();
         double var16 = var2 - var0;
         double var14 = var6 * var16;
         return var0 + var14;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 836372859) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1498372583
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1326454615
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 868434103
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f685[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f685[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f685[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f685[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f685[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f685[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f685[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f685[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f685[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f685[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f685[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f685[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f685[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f685[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f685[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var6 = 980176908;
      int var3 = new Random(7600548447052354773L).nextInt();
      f682 = 993509541 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -748519327) {
         f681 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -748519327) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1790327816
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1311251544
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 495128741
         );

         throw new RuntimeException();
      }
   }

   public static String walsnoquan(byte[] var0, int var1) {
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
         byte[] var28 = f684;
         int var35 = f684.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m492() {
      return new byte[]{
         11,
         116,
         124,
         30,
         89,
         5,
         5,
         75,
         36,
         2,
         121,
         19,
         109,
         127,
         104,
         23,
         71,
         64,
         9,
         20,
         31,
         40,
         33,
         62,
         22,
         91,
         57,
         86,
         83,
         77,
         118,
         79,
         11,
         17,
         76,
         43,
         32,
         75,
         46,
         59,
         45,
         116
      };
   }

   private static int m493(int var0, int var1) {
      return var1 ^ var0;
   }

   public static final class AimResult {
      public final BlockPos blockPos;
      public final EnumFacing face;
      public final float yaw;
      public final float pitch;
      private static int f1913;
      private transient int f1914;
      private static String[] f1915 = new String[17];

      public AimResult(BlockPos var1, EnumFacing var2, float var3, float var4) {
         int var16 = 754635075;
         super();

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
               case 119921035:
               case 121239462:
                  var16 = 694720254;
                  this.f1914 = 524408616 ^ f1913;
                  var16 = m1962(var16, 67383334);
                  var16 = 1030801256 ^ var16;
                  this.blockPos = var1;
                  var16 = 1333269134 ^ var16;
                  this.face = var2;
                  var16 = 1898784726 ^ var16;
                  this.yaw = var3;
                  var16 = 615582510 ^ var16;
                  this.pitch = var4;
                  int var10000 = 989071170 ^ var16;
                  return;
               case 351864317:
                  break;
               case 1876304176:
               default:
                  throw new IllegalAccessException();
            }
         }
      }

      static {
         f1915[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
         f1915[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
         f1915[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
         f1915[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
         f1915[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
         f1915[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
         f1915[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
         f1915[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
         f1915[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
         f1915[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
         f1915[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
         f1915[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
         f1915[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
         f1915[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
         f1915[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
         f1915[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
         f1915[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
         int var3 = new Random(-8004043832426272251L).nextInt();
         f1913 = 1264787089 ^ var3;
      }

      private static int m1962(int var0, int var1) {
         return var0 ^ var1;
      }
   }

   private static final class Candidate {
      final double cost;
      final float yaw;
      final float pitch;
      private static int f2475;
      private transient int f2476;
      private static String[] f2477 = new String[18];

      Candidate(double var1, float var3, float var4) {
         int var15 = 1206601809;
         super();

         label24:
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
               case 74736235:
               case 190290935:
                  var15 = 1341685681;
                  this.f2476 = 1965742881 ^ f2475;

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                        case 183580830:
                           var15 = 1567400693;
                           break label24;
                        case 438341951:
                           break;
                        case 589908512:
                           break label24;
                        case 1225161889:
                        default:
                           throw new IllegalAccessException();
                     }
                  }
               case 685332297:
               default:
                  throw new IllegalAccessException();
               case 1825921993:
            }
         }

         var15 = 144089347 ^ var15;
         this.cost = var1;
         var15 = 323890349 ^ var15;
         this.yaw = var3;
         var15 = 323551601 ^ var15;
         this.pitch = var4;
         int var10000 = 1939901509 ^ var15;
      }

      static {
         f2477[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2477[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         int var3 = new Random(-6133354805889819265L).nextInt();
         f2475 = -688928829 ^ var3;
      }
   }
}
