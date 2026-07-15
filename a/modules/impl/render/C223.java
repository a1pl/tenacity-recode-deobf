package a.modules.impl.render;

import java.awt.Color;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.player.inventory.ContainerLocalMenu;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C223 extends C72 {
   private final C60 f1275;
   private final C60 f1276;
   private final C60 f1277;
   private final C60 f1278;
   private final C295 f1279;
   private final C295 f1280;
   private final C295 f1281;
   private final C60 f1282;
   public static final C295 silent;
   public static C295 stealingIndicator;
   public static C295 titleCheck;
   public static C295 freeLook;
   private final List<BlockPos> f1283;
   private final C311 f1284;
   public static boolean stealing;
   private boolean f1285;
   private long f1286;
   private static int f1287;
   private transient int f1288;
   private static String f1289;
   private static String[] f1290;

   public C223() {
      int var125 = 2039303698;
      C16 var3 = C16.PLAYER;
      super("ChestStealer", var3, "auto loot chests");
      m1079(var125, 1724311655);
      var125 = 525051509;
      this.f1288 = 826151293 ^ f1287;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var125)) {
            case 211979721:
               var125 = 41747055;
            case 1512095917:
               var125 = 1605196547 ^ var125;
               C60 var29 = new C60("Delay", 100.0, 500.0, 0.0, 10.0);
               this.f1275 = var29;
               var125 = 1364956710 ^ var125;
               C60 var30 = new C60("Open Delay", 100.0, 500.0, 0.0, 10.0);
               this.f1276 = var30;
               var125 = 96781238 ^ var125;
               C60 var31 = new C60("Close Delay", 100.0, 500.0, 0.0, 10.0);
               this.f1277 = var31;
               var125 = 1988610968 ^ var125;
               C60 var32 = new C60("Randomize", 0.0, 300.0, 0.0, 5.0);
               this.f1278 = var32;
               var125 = 942503917 ^ var125;
               C295 var33 = new C295("Auto Close", true);
               this.f1279 = var33;
               var125 = 1077857449 ^ var125;
               C295 var34 = new C295("Smart", true);
               this.f1280 = var34;
               var125 = 1249739969 ^ var125;
               C295 var35 = new C295("Aura", false);
               this.f1281 = var35;
               var125 = 434096497 ^ var125;
               C60 var36 = new C60("Aura Range", 3.0, 6.0, 1.0, 1.0);
               this.f1282 = var36;
               var125 = 249197921 ^ var125;
               ArrayList var37 = new ArrayList();
               this.f1283 = var37;
               var125 = 2075400793 ^ var125;
               C311 var38 = new C311();
               this.f1284 = var38;
               var125 = 1655494411 ^ var125;
               this.f1285 = true;
               var125 = 1988070978 ^ var125;
               this.f1286 = 0L;
               var125 = 533359791 ^ var125;
               C60 var26 = this.f1282;
               C295 var43 = this.f1281;
               Predicate var47 = C381.BOOLEAN_CONDITION;
               var26.addParent(var43, var47);
               var125 = 645785522 ^ var125;
               C295 var27 = stealingIndicator;
               C295 var44 = silent;
               Predicate var48 = C381.BOOLEAN_CONDITION;
               var27.addParent(var44, var48);
               var125 = 1530501545 ^ var125;
               C41[] var46 = new C41[12];
               C60 var81 = this.f1275;
               var46[0] = var81;
               C60 var83 = this.f1276;
               var46[1] = var83;
               C60 var85 = this.f1277;
               var46[2] = var85;
               C60 var87 = this.f1278;
               var46[3] = var87;
               C295 var89 = this.f1279;
               var46[4] = var89;
               C295 var91 = this.f1280;
               var46[5] = var91;
               C295 var93 = this.f1281;
               var46[6] = var93;
               C60 var95 = this.f1282;
               var46[7] = var95;
               C295 var96 = titleCheck;
               var46[8] = var96;
               C295 var97 = freeLook;
               var46[9] = var97;
               C295 var98 = silent;
               var46[10] = var98;
               C295 var99 = stealingIndicator;
               var46[11] = var99;
               this.addSettings(var46);
               int var10000 = 1294586894 ^ var125;
               return;
            case 1406966729:
               break;
            case 1987350116:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var391;
      label1745: {
         label1933: {
            label1742: {
               label1908: {
                  label1740: {
                     label1739: {
                        label1738: {
                           label1737: {
                              label1736: {
                                 label1735: {
                                    label1734: {
                                       label1733: {
                                          label1909: {
                                             label1731: {
                                                label1730: {
                                                   label1729: {
                                                      label1728: {
                                                         label1727: {
                                                            label1726: {
                                                               label1725: {
                                                                  label1724: {
                                                                     label1910: {
                                                                        label1722: {
                                                                           label1721: {
                                                                              label1720: {
                                                                                 label1719: {
                                                                                    label1911: {
                                                                                       label1717: {
                                                                                          label1716: {
                                                                                             label1715: {
                                                                                                label1714: {
                                                                                                   label1713: {
                                                                                                      label1712: {
                                                                                                         label1711: {
                                                                                                            label1710: {
                                                                                                               label1709: {
                                                                                                                  label1912: {
                                                                                                                     label1800: {
                                                                                                                        var391 = 142600462;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var391
                                                                                                                           )
                                                                                                                           == 1140803696) {
                                                                                                                           var391 = 1294557626;
                                                                                                                           if (var1.isPost()) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 == 1766526418) {
                                                                                                                                 return;
                                                                                                                              }

                                                                                                                              do {
                                                                                                                                 while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != 1766526418
                                                                                                                                 ) {
                                                                                                                                 }
                                                                                                                              } while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != 534405884
                                                                                                                              );

                                                                                                                              throw new IllegalAccessException(
                                                                                                                                 "double"
                                                                                                                              );
                                                                                                                           }

                                                                                                                           var391 = 1775752818;
                                                                                                                           String var247;
                                                                                                                           if (this.f1280.isEnabled()) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != 1321120659) {
                                                                                                                                 break label1730;
                                                                                                                              }

                                                                                                                              var391 = 33585574;
                                                                                                                              var247 = gqtyqpxjqc(
                                                                                                                                 m1075(), var391
                                                                                                                              );
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != 268684592) {
                                                                                                                                 break label1725;
                                                                                                                              }

                                                                                                                              var391 = 516538471;

                                                                                                                              try {
                                                                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != 195492366) {
                                                                                                                                    throw null;
                                                                                                                                 }

                                                                                                                                 throw new RuntimeException();
                                                                                                                              } catch (RuntimeException var370) {
                                                                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                    var391
                                                                                                                                 )) {
                                                                                                                                    case -1677639519:
                                                                                                                                       var391 = 1412830860;
                                                                                                                                       break;
                                                                                                                                    case -162659528:
                                                                                                                                       var391 = 2038431487;
                                                                                                                                       break;
                                                                                                                                    default:
                                                                                                                                       throw new RuntimeException(
                                                                                                                                          "Error in hash"
                                                                                                                                       );
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != -872417285) {
                                                                                                                                 break label1742;
                                                                                                                              }

                                                                                                                              var391 = 373157168 ^ var391;
                                                                                                                           } else {
                                                                                                                              label1702:
                                                                                                                              while (true) {
                                                                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var391
                                                                                                                                 )) {
                                                                                                                                    case 219301547:
                                                                                                                                       var391 = 1243158954;
                                                                                                                                       break label1702;
                                                                                                                                    case 548315143:
                                                                                                                                       break;
                                                                                                                                    case 887975917:
                                                                                                                                       break label1702;
                                                                                                                                    case 2119617135:
                                                                                                                                    default:
                                                                                                                                       break label1800;
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              var247 = null;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != 1355337042) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 1355337042
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != (757057696 ^ var391)
                                                                                                                                 );

                                                                                                                                 int var561 = 231450548
                                                                                                                                    ^ var391;
                                                                                                                                 throw new IOException("double");
                                                                                                                              }

                                                                                                                              var391 = 626723429 ^ var391;
                                                                                                                           }

                                                                                                                           this.setSuffix(var247);
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var391
                                                                                                                              )
                                                                                                                              != 2047909499) {
                                                                                                                              break label1912;
                                                                                                                           }

                                                                                                                           var391 = 1211276646 ^ var391;
                                                                                                                           if (this.f1281.isEnabled()
                                                                                                                              == (661687977 ^ var391)) {
                                                                                                                              var391 = 1349563150 ^ var391;
                                                                                                                           } else {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != 998536521) {
                                                                                                                                 break label1737;
                                                                                                                              }

                                                                                                                              var391 = 1575420040 ^ var391;
                                                                                                                              int var10 = this.f1282
                                                                                                                                 .getValue()
                                                                                                                                 .intValue();
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != -725847797) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -725847797
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != (1765578515 ^ var391)
                                                                                                                                 );

                                                                                                                                 int var437 = 406420872
                                                                                                                                    ^ var391;
                                                                                                                                 throw new RuntimeException(
                                                                                                                                    "double"
                                                                                                                                 );
                                                                                                                              }

                                                                                                                              var391 = 678604660 ^ var391;
                                                                                                                              int var11 = -var10;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != -1758917974) {
                                                                                                                                 break label1717;
                                                                                                                              }

                                                                                                                              var391 = 1184720203 ^ var391;

                                                                                                                              while (var11 < var10) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != -1547558672) {
                                                                                                                                    break label1733;
                                                                                                                                 }

                                                                                                                                 var391 = 1892871109 ^ var391;
                                                                                                                                 int var12 = -var10;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != 626360027) {
                                                                                                                                    break label1720;
                                                                                                                                 }

                                                                                                                                 var391 = 209351507 ^ var391;

                                                                                                                                 while (var12 < var10) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != 1183245379) {
                                                                                                                                       break label1731;
                                                                                                                                    }

                                                                                                                                    var391 = 1757563617
                                                                                                                                       ^ var391;
                                                                                                                                    int var13 = -var10;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != 9745224) {
                                                                                                                                       break label1721;
                                                                                                                                    }

                                                                                                                                    var391 = 2030703675
                                                                                                                                       ^ var391;

                                                                                                                                    label1501:
                                                                                                                                    while (var13 < var10) {
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -926674285) {
                                                                                                                                          do {
                                                                                                                                             while (
                                                                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != -926674285
                                                                                                                                             ) {
                                                                                                                                             }
                                                                                                                                          } while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                   1538142910
                                                                                                                                                      ^ var391
                                                                                                                                                )
                                                                                                                                          );

                                                                                                                                          int var432 = 445480087
                                                                                                                                             ^ var391;
                                                                                                                                          throw new IOException(
                                                                                                                                             "double"
                                                                                                                                          );
                                                                                                                                       }

                                                                                                                                       var391 = 1003992934
                                                                                                                                          ^ var391;
                                                                                                                                       double var249 = mc.thePlayer
                                                                                                                                          .posX;
                                                                                                                                       double var292 = var11;
                                                                                                                                       double var251 = var249
                                                                                                                                          + var292;
                                                                                                                                       double var296 = mc.thePlayer
                                                                                                                                          .posY;
                                                                                                                                       double var323 = var12;
                                                                                                                                       double var298 = var296
                                                                                                                                          + var323;
                                                                                                                                       double var327 = mc.thePlayer
                                                                                                                                          .posZ;
                                                                                                                                       double var349 = var13;
                                                                                                                                       double var329 = var327
                                                                                                                                          + var349;
                                                                                                                                       BlockPos var41 = new BlockPos(
                                                                                                                                          var251,
                                                                                                                                          var298,
                                                                                                                                          var329
                                                                                                                                       );
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 377072034) {
                                                                                                                                          break label1739;
                                                                                                                                       }

                                                                                                                                       var391 = 1259149135
                                                                                                                                          ^ var391;
                                                                                                                                       Block var43 = var41.getBlock();
                                                                                                                                       BlockChest var208 = Blocks.chest;
                                                                                                                                       if (var43 == var208) {
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 1309742040) {
                                                                                                                                             do {
                                                                                                                                                while (
                                                                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      != 1309742040
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                             } while (
                                                                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != (
                                                                                                                                                      1856841402
                                                                                                                                                         ^ var391
                                                                                                                                                   )
                                                                                                                                             );

                                                                                                                                             int var429 = 1049870200
                                                                                                                                                ^ var391;
                                                                                                                                             throw new IOException(
                                                                                                                                                "double"
                                                                                                                                             );
                                                                                                                                          }

                                                                                                                                          var391 = 1456546753
                                                                                                                                             ^ var391;
                                                                                                                                          List var45 = this.f1283;
                                                                                                                                          if (var45.contains(
                                                                                                                                                var41
                                                                                                                                             )
                                                                                                                                             == (
                                                                                                                                                1595081146
                                                                                                                                                   ^ var391
                                                                                                                                             )) {
                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != -124252718) {
                                                                                                                                                break label1729;
                                                                                                                                             }

                                                                                                                                             var391 = 755929520
                                                                                                                                                ^ var391;
                                                                                                                                             PlayerControllerMP var48 = mc.playerController;
                                                                                                                                             EntityPlayerSP var211 = mc.thePlayer;
                                                                                                                                             WorldClient var254 = mc.theWorld;
                                                                                                                                             ItemStack var285 = mc.thePlayer
                                                                                                                                                .getHeldItem();
                                                                                                                                             EnumFacing var7 = EnumFacing.UP;
                                                                                                                                             Vec3 var331 = new Vec3(
                                                                                                                                                var41
                                                                                                                                             );
                                                                                                                                             if (var48.onPlayerRightClick(
                                                                                                                                                   var211,
                                                                                                                                                   var254,
                                                                                                                                                   var285,
                                                                                                                                                   var41,
                                                                                                                                                   var7,
                                                                                                                                                   var331
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                   1914540042
                                                                                                                                                      ^ var391
                                                                                                                                                )) {
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != -1863548845
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1724;
                                                                                                                                                }

                                                                                                                                                var391 = 542669958
                                                                                                                                                   ^ var391;
                                                                                                                                                mc.thePlayer
                                                                                                                                                   .swingItem();
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != -1842387870
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1715;
                                                                                                                                                }

                                                                                                                                                var391 = 1574476167
                                                                                                                                                   ^ var391;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != 2095818840
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1728;
                                                                                                                                                }

                                                                                                                                                var391 = 72532445
                                                                                                                                                   ^ var391;
                                                                                                                                                double var54 = var41.getX();
                                                                                                                                                double var56 = var54
                                                                                                                                                   + 0.5;
                                                                                                                                                double var259 = mc.thePlayer
                                                                                                                                                   .posX;
                                                                                                                                                double var58 = var56
                                                                                                                                                   - var259;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != 1585292976
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1734;
                                                                                                                                                }

                                                                                                                                                var391 = 1707378069
                                                                                                                                                   ^ var391;
                                                                                                                                                double var263 = var41.getY();
                                                                                                                                                double var265 = var263
                                                                                                                                                   + 0.5;
                                                                                                                                                double var305 = mc.thePlayer
                                                                                                                                                   .posY;
                                                                                                                                                double var335 = mc.thePlayer
                                                                                                                                                   .getEyeHeight();
                                                                                                                                                double var307 = var305
                                                                                                                                                   + var335;
                                                                                                                                                double var267 = var265
                                                                                                                                                   - var307;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != 1884916251
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   do {
                                                                                                                                                      while (
                                                                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                               var391
                                                                                                                                                            )
                                                                                                                                                            != 1884916251
                                                                                                                                                      ) {
                                                                                                                                                      }
                                                                                                                                                   } while (
                                                                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var391
                                                                                                                                                         )
                                                                                                                                                         != (
                                                                                                                                                            985567202
                                                                                                                                                               ^ var391
                                                                                                                                                         )
                                                                                                                                                   );

                                                                                                                                                   int var428 = 1152660290
                                                                                                                                                      ^ var391;
                                                                                                                                                   throw new RuntimeException(
                                                                                                                                                      "double"
                                                                                                                                                   );
                                                                                                                                                }

                                                                                                                                                var391 = 1756396417
                                                                                                                                                   ^ var391;
                                                                                                                                                double var311 = var41.getZ();
                                                                                                                                                double var313 = var311
                                                                                                                                                   + 0.5;
                                                                                                                                                double var341 = mc.thePlayer
                                                                                                                                                   .posZ;
                                                                                                                                                double var315 = var313
                                                                                                                                                   - var341;
                                                                                                                                                float var345 = mc.thePlayer
                                                                                                                                                   .rotationYaw;
                                                                                                                                                float var348 = mc.thePlayer
                                                                                                                                                   .rotationPitch;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != 903501328
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1933;
                                                                                                                                                }

                                                                                                                                                var391 = 1889553040
                                                                                                                                                   ^ var391;
                                                                                                                                                float[] var15 = C274.getRotationsTo(
                                                                                                                                                   var58,
                                                                                                                                                   var267,
                                                                                                                                                   var315,
                                                                                                                                                   var345,
                                                                                                                                                   var348
                                                                                                                                                );
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != -1328020845
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1910;
                                                                                                                                                }

                                                                                                                                                var391 = 1194278110
                                                                                                                                                   ^ var391;
                                                                                                                                                byte var269 = (byte)(
                                                                                                                                                   825506956
                                                                                                                                                      ^ var391
                                                                                                                                                );
                                                                                                                                                float var213 = var15[var269];
                                                                                                                                                byte var286 = (byte)(
                                                                                                                                                   825506957
                                                                                                                                                      ^ var391
                                                                                                                                                );
                                                                                                                                                float var271 = var15[var286];
                                                                                                                                                var1.setRotations(
                                                                                                                                                   var213,
                                                                                                                                                   var271
                                                                                                                                                );
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != -1985878943
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1738;
                                                                                                                                                }

                                                                                                                                                var391 = 760584383
                                                                                                                                                   ^ var391;
                                                                                                                                                EntityPlayerSP var63 = mc.thePlayer;
                                                                                                                                                EntityPlayerSP var215 = mc.thePlayer;
                                                                                                                                                byte var287 = (byte)(
                                                                                                                                                   476161075
                                                                                                                                                      ^ var391
                                                                                                                                                );
                                                                                                                                                float var273 = var15[var287];
                                                                                                                                                var215.renderYawOffset = var273;
                                                                                                                                                var63.rotationYawHead = var273;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != -485678696
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1933;
                                                                                                                                                }

                                                                                                                                                var391 = 1513312106
                                                                                                                                                   ^ var391;
                                                                                                                                                EntityPlayerSP var65 = mc.thePlayer;
                                                                                                                                                byte var274 = (byte)(
                                                                                                                                                   1179839320
                                                                                                                                                      ^ var391
                                                                                                                                                );
                                                                                                                                                float var217 = var15[var274];
                                                                                                                                                var65.rotationPitchHead = var217;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != 848779978
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1728;
                                                                                                                                                }

                                                                                                                                                var391 = 1307792022
                                                                                                                                                   ^ var391;
                                                                                                                                                List var67 = this.f1283;
                                                                                                                                                var67.add(var41);
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != 1561185912
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1908;
                                                                                                                                                }

                                                                                                                                                var391 = 495076545
                                                                                                                                                   ^ var391;
                                                                                                                                             } else {
                                                                                                                                                var391 = m1079(
                                                                                                                                                   var391,
                                                                                                                                                   1681812740
                                                                                                                                                );
                                                                                                                                             }
                                                                                                                                          } else {
                                                                                                                                             var391 = 1227947188
                                                                                                                                                ^ var391;
                                                                                                                                          }
                                                                                                                                       } else {
                                                                                                                                          var391 = 534896501
                                                                                                                                             ^ var391;
                                                                                                                                       }

                                                                                                                                       var13 += 371457295
                                                                                                                                          ^ var391;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -1323308944) {
                                                                                                                                          break label1727;
                                                                                                                                       }

                                                                                                                                       label1298:
                                                                                                                                       while (true) {
                                                                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                             var391
                                                                                                                                          )) {
                                                                                                                                             case 182824040:
                                                                                                                                                var391 ^= 1854456148;
                                                                                                                                                break label1298;
                                                                                                                                             case 226900356:
                                                                                                                                             default:
                                                                                                                                                break label1742;
                                                                                                                                             case 1205514474:
                                                                                                                                                break label1298;
                                                                                                                                             case 1460265805:
                                                                                                                                          }
                                                                                                                                       }

                                                                                                                                       try {
                                                                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 164346949) {
                                                                                                                                             throw null;
                                                                                                                                          }

                                                                                                                                          throw new IllegalAccessException();
                                                                                                                                       } catch (IllegalAccessException var372) {
                                                                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                             var391
                                                                                                                                          )) {
                                                                                                                                             case -1503326336:
                                                                                                                                                var391 = 1982091427
                                                                                                                                                   ^ var391;
                                                                                                                                                break;
                                                                                                                                             case -983964973:
                                                                                                                                                var391 = 440651017
                                                                                                                                                   ^ var391;
                                                                                                                                                break;
                                                                                                                                             default:
                                                                                                                                                throw new IOException(
                                                                                                                                                   "Error in hash"
                                                                                                                                                );
                                                                                                                                          }

                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 390564507) {
                                                                                                                                             break label1745;
                                                                                                                                          }

                                                                                                                                          while (true) {
                                                                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                var391
                                                                                                                                             )) {
                                                                                                                                                case 262353272:
                                                                                                                                                   var391 ^= 468742913;
                                                                                                                                                   continue label1501;
                                                                                                                                                case 776845365:
                                                                                                                                                default:
                                                                                                                                                   do {
                                                                                                                                                      while (
                                                                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                               var391
                                                                                                                                                            )
                                                                                                                                                            != 1174057793
                                                                                                                                                      ) {
                                                                                                                                                      }
                                                                                                                                                   } while (
                                                                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var391
                                                                                                                                                         )
                                                                                                                                                         != (
                                                                                                                                                            1378597874
                                                                                                                                                               ^ var391
                                                                                                                                                         )
                                                                                                                                                   );

                                                                                                                                                   int var431 = 130304514
                                                                                                                                                      ^ var391;
                                                                                                                                                   throw new IllegalAccessException(
                                                                                                                                                      "double"
                                                                                                                                                   );
                                                                                                                                                case 1730472518:
                                                                                                                                                   continue label1501;
                                                                                                                                                case 1782053421:
                                                                                                                                             }
                                                                                                                                          }
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    var391 = m1079(
                                                                                                                                       var391, 105970701
                                                                                                                                    );
                                                                                                                                    var12 += 2135457374
                                                                                                                                       ^ var391;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != -96210181) {
                                                                                                                                       do {
                                                                                                                                          while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != -96210181
                                                                                                                                          ) {
                                                                                                                                          }
                                                                                                                                       } while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != (
                                                                                                                                                607168288
                                                                                                                                                   ^ var391
                                                                                                                                             )
                                                                                                                                       );

                                                                                                                                       int var435 = 211439742
                                                                                                                                          ^ var391;
                                                                                                                                       throw new IllegalAccessException(
                                                                                                                                          "double"
                                                                                                                                       );
                                                                                                                                    }

                                                                                                                                    var391 = 1671899275
                                                                                                                                       ^ var391;

                                                                                                                                    try {
                                                                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 135242965) {
                                                                                                                                          throw null;
                                                                                                                                       }

                                                                                                                                       throw new RuntimeException();
                                                                                                                                    } catch (RuntimeException var371) {
                                                                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                          var391
                                                                                                                                       )) {
                                                                                                                                          case -411388256:
                                                                                                                                             var391 = 1880205255
                                                                                                                                                ^ var391;
                                                                                                                                             break;
                                                                                                                                          case 1612859881:
                                                                                                                                             var391 = 1090172974
                                                                                                                                                ^ var391;
                                                                                                                                             break;
                                                                                                                                          default:
                                                                                                                                             throw new IOException(
                                                                                                                                                "Error in hash"
                                                                                                                                             );
                                                                                                                                       }

                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 1744275611) {
                                                                                                                                          break label1745;
                                                                                                                                       }

                                                                                                                                       var391 = 70135195
                                                                                                                                          ^ var391;
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 var391 = 1392714438 ^ var391;
                                                                                                                                 var11 += 1003748943 ^ var391;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != -559943055) {
                                                                                                                                    break label1911;
                                                                                                                                 }

                                                                                                                                 var391 = m1079(
                                                                                                                                    var391, 1932012838
                                                                                                                                 );

                                                                                                                                 try {
                                                                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != 224895330) {
                                                                                                                                       throw null;
                                                                                                                                    }

                                                                                                                                    throw new IllegalAccessException();
                                                                                                                                 } catch (IllegalAccessException var377) {
                                                                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                       var391
                                                                                                                                    )) {
                                                                                                                                       case -1204132808:
                                                                                                                                          var391 = 302277512
                                                                                                                                             ^ var391;
                                                                                                                                          break;
                                                                                                                                       case 1205771074:
                                                                                                                                          var391 = 1308163175
                                                                                                                                             ^ var391;
                                                                                                                                          break;
                                                                                                                                       default:
                                                                                                                                          throw new IOException(
                                                                                                                                             "Error in hash"
                                                                                                                                          );
                                                                                                                                    }

                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != 672757880) {
                                                                                                                                       do {
                                                                                                                                          while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != 672757880
                                                                                                                                          ) {
                                                                                                                                          }
                                                                                                                                       } while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != (
                                                                                                                                                1193806524
                                                                                                                                                   ^ var391
                                                                                                                                             )
                                                                                                                                       );

                                                                                                                                       int var436 = 1029755553
                                                                                                                                          ^ var391;
                                                                                                                                       throw new IllegalAccessException(
                                                                                                                                          "double"
                                                                                                                                       );
                                                                                                                                    }

                                                                                                                                    var391 = m1079(
                                                                                                                                       var391, 293301009
                                                                                                                                    );
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              var391 = 1668839865 ^ var391;
                                                                                                                           }

                                                                                                                           if (mc.thePlayer.openContainer instanceof ContainerChest
                                                                                                                              == (1996504487 ^ var391)) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 == -1207833285) {
                                                                                                                                 var391 = 1622113260 ^ var391;
                                                                                                                                 if (this.f1285
                                                                                                                                    != (397362763 ^ var391)) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       == -1116065192) {
                                                                                                                                       int var558 = 1058017315
                                                                                                                                          ^ var391;
                                                                                                                                       return;
                                                                                                                                    }

                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != -1116065192
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != (73066219 ^ var391)
                                                                                                                                    );

                                                                                                                                    int var557 = 554865383
                                                                                                                                       ^ var391;
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }

                                                                                                                                 var391 = m1079(
                                                                                                                                    var391, 1239549084
                                                                                                                                 );
                                                                                                                                 byte var219 = (byte)(
                                                                                                                                    1582121686 ^ var391
                                                                                                                                 );
                                                                                                                                 this.f1285 = (boolean)var219;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    == -227928390) {
                                                                                                                                    var391 = 1918158211
                                                                                                                                       ^ var391;
                                                                                                                                    this.f1286 = 0L;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       == 1623997089) {
                                                                                                                                       int var556 = 1398377030
                                                                                                                                          ^ var391;
                                                                                                                                       return;
                                                                                                                                    }
                                                                                                                                    break label1908;
                                                                                                                                 }
                                                                                                                                 break label1739;
                                                                                                                              }
                                                                                                                              break label1729;
                                                                                                                           }

                                                                                                                           label1677:
                                                                                                                           while (true) {
                                                                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var391
                                                                                                                              )) {
                                                                                                                                 case 110100595:
                                                                                                                                    var391 ^= 971783129;
                                                                                                                                    break label1677;
                                                                                                                                 case 784189429:
                                                                                                                                 default:
                                                                                                                                    break label1709;
                                                                                                                                 case 1231624185:
                                                                                                                                    break;
                                                                                                                                 case 1673111570:
                                                                                                                                    break label1677;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           ContainerChest var352 = (ContainerChest)mc.thePlayer
                                                                                                                              .openContainer;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var391
                                                                                                                              )
                                                                                                                              != 2002793458) {
                                                                                                                              break label1710;
                                                                                                                           }

                                                                                                                           var391 = 1374810864 ^ var391;
                                                                                                                           IInventory var353 = var352.getLowerChestInventory();
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var391
                                                                                                                              )
                                                                                                                              != -118512528) {
                                                                                                                              do {
                                                                                                                                 while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != -118512528
                                                                                                                                 ) {
                                                                                                                                 }
                                                                                                                              } while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != (431434575 ^ var391)
                                                                                                                              );

                                                                                                                              int var541 = 1715546171 ^ var391;
                                                                                                                              throw new IOException("double");
                                                                                                                           }

                                                                                                                           var391 = 1360732017 ^ var391;
                                                                                                                           if (titleCheck.isEnabled()
                                                                                                                              != (1309076479 ^ var391)) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != 1882677242) {
                                                                                                                                 break label1912;
                                                                                                                              }

                                                                                                                              var391 = 1599768747 ^ var391;
                                                                                                                              if (var353 instanceof ContainerLocalMenu
                                                                                                                                 == (291267412 ^ var391)) {
                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var391
                                                                                                                                    )) {
                                                                                                                                       case 27463982:
                                                                                                                                          int var440 = 718794731
                                                                                                                                             ^ var391;
                                                                                                                                          return;
                                                                                                                                       case 79328575:
                                                                                                                                          return;
                                                                                                                                       case 1045519850:
                                                                                                                                          break;
                                                                                                                                       case 1259975120:
                                                                                                                                       default:
                                                                                                                                          break label1739;
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != -1964828000) {
                                                                                                                                 break label1740;
                                                                                                                              }

                                                                                                                              var391 = 838019884 ^ var391;
                                                                                                                              if (((ContainerLocalMenu)var353).realChest
                                                                                                                                 == (548358264 ^ var391)) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != 91898817) {
                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 91898817
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != (
                                                                                                                                             372006843 ^ var391
                                                                                                                                          )
                                                                                                                                    );

                                                                                                                                    int var439 = 1979625989
                                                                                                                                       ^ var391;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }

                                                                                                                                 int var438 = 455394503
                                                                                                                                    ^ var391;
                                                                                                                                 return;
                                                                                                                              }

                                                                                                                              var391 = 1359173469 ^ var391;
                                                                                                                           } else {
                                                                                                                              var391 = m1079(var391, 1068168410);
                                                                                                                           }

                                                                                                                           ArrayList var90 = new ArrayList();
                                                                                                                           ArrayList var354 = var90;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var391
                                                                                                                              )
                                                                                                                              != -1923024597) {
                                                                                                                              break label1711;
                                                                                                                           }

                                                                                                                           var391 = 116458702 ^ var391;
                                                                                                                           int var355 = (byte)(
                                                                                                                              2002590699 ^ var391
                                                                                                                           );
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var391
                                                                                                                              )
                                                                                                                              != -1159143589) {
                                                                                                                              break label1712;
                                                                                                                           }

                                                                                                                           var391 = 351855955 ^ var391;

                                                                                                                           label1582:
                                                                                                                           while (true) {
                                                                                                                              int var223 = var353.getSizeInventory();
                                                                                                                              if (var355 >= var223) {
                                                                                                                                 var391 = m1079(
                                                                                                                                    var391, 60597275
                                                                                                                                 );
                                                                                                                                 long var356;
                                                                                                                                 if (this.f1285
                                                                                                                                    != (1614371491 ^ var391)) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != 30070043) {
                                                                                                                                       do {
                                                                                                                                          while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != 30070043
                                                                                                                                          ) {
                                                                                                                                          }
                                                                                                                                       } while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != (
                                                                                                                                                352404176
                                                                                                                                                   ^ var391
                                                                                                                                             )
                                                                                                                                       );

                                                                                                                                       int var455 = 1008506805
                                                                                                                                          ^ var391;
                                                                                                                                       throw new IllegalAccessException(
                                                                                                                                          "double"
                                                                                                                                       );
                                                                                                                                    }

                                                                                                                                    var391 = 1927389209
                                                                                                                                       ^ var391;
                                                                                                                                    var356 = this.f1276
                                                                                                                                       .getValue()
                                                                                                                                       .longValue();
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != -1765288496) {
                                                                                                                                       break label1909;
                                                                                                                                    }

                                                                                                                                    var391 = 639579389 ^ var391;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != -1505856967) {
                                                                                                                                       break label1737;
                                                                                                                                    }

                                                                                                                                    var391 = m1079(
                                                                                                                                       var391, 1482345300
                                                                                                                                    );

                                                                                                                                    try {
                                                                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 40916297) {
                                                                                                                                          throw null;
                                                                                                                                       }

                                                                                                                                       throw new RuntimeException();
                                                                                                                                    } catch (RuntimeException var369) {
                                                                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                          var391
                                                                                                                                       )) {
                                                                                                                                          case -840823343:
                                                                                                                                             var391 = 1486858658
                                                                                                                                                ^ var391;
                                                                                                                                             break;
                                                                                                                                          case 1692936347:
                                                                                                                                             var391 = m1079(
                                                                                                                                                var391,
                                                                                                                                                230616331
                                                                                                                                             );
                                                                                                                                             break;
                                                                                                                                          default:
                                                                                                                                             throw new IOException(
                                                                                                                                                "Error in hash"
                                                                                                                                             );
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != 153043139) {
                                                                                                                                       break label1713;
                                                                                                                                    }

                                                                                                                                    var391 = 567444662 ^ var391;
                                                                                                                                 } else {
                                                                                                                                    label1667:
                                                                                                                                    while (true) {
                                                                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                          var391
                                                                                                                                       )) {
                                                                                                                                          case 175079330:
                                                                                                                                             var391 ^= 69999199;
                                                                                                                                             break label1667;
                                                                                                                                          case 884645381:
                                                                                                                                             break;
                                                                                                                                          case 1163872387:
                                                                                                                                          default:
                                                                                                                                             break label1713;
                                                                                                                                          case 1862963755:
                                                                                                                                             break label1667;
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    if (var354.isEmpty()
                                                                                                                                       != (1679114492 ^ var391)
                                                                                                                                       )
                                                                                                                                     {
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 548014051) {
                                                                                                                                          break label1735;
                                                                                                                                       }

                                                                                                                                       var391 = 397529084
                                                                                                                                          ^ var391;
                                                                                                                                       var356 = this.f1277
                                                                                                                                          .getValue()
                                                                                                                                          .longValue();
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -1658554365) {
                                                                                                                                          break label1728;
                                                                                                                                       }

                                                                                                                                       var391 = 1846952289
                                                                                                                                          ^ var391;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -308907256) {
                                                                                                                                          while (true) {
                                                                                                                                             while (
                                                                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != -308907256
                                                                                                                                             ) {
                                                                                                                                             }

                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                   548358333
                                                                                                                                                      ^ var391
                                                                                                                                                )) {
                                                                                                                                                int var459 = 900535971
                                                                                                                                                   ^ var391;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      == -1204132808
                                                                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      == (
                                                                                                                                                         249995950
                                                                                                                                                            ^ var391
                                                                                                                                                      )) {
                                                                                                                                                   var459 = 532936654
                                                                                                                                                      ^ var391;
                                                                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var391
                                                                                                                                                         )
                                                                                                                                                         == 930426074
                                                                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var391
                                                                                                                                                         )
                                                                                                                                                         == (
                                                                                                                                                            615082018
                                                                                                                                                               ^ var391
                                                                                                                                                         )) {
                                                                                                                                                      var459 = 233906940
                                                                                                                                                         ^ var391;
                                                                                                                                                      throw new RuntimeException(
                                                                                                                                                         "double"
                                                                                                                                                      );
                                                                                                                                                   }
                                                                                                                                                }
                                                                                                                                             }
                                                                                                                                          }
                                                                                                                                       }

                                                                                                                                       label1459:
                                                                                                                                       while (true) {
                                                                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                             var391
                                                                                                                                          )) {
                                                                                                                                             case 160068201:
                                                                                                                                                var391 ^= 1474449922;
                                                                                                                                             case 250521860:
                                                                                                                                                try {
                                                                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      != 268199087
                                                                                                                                                      )
                                                                                                                                                    {
                                                                                                                                                      throw null;
                                                                                                                                                   }

                                                                                                                                                   throw new IllegalAccessException();
                                                                                                                                                } catch (IllegalAccessException var368) {
                                                                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                      var391
                                                                                                                                                   )) {
                                                                                                                                                      case -1176088486:
                                                                                                                                                         var391 = m1079(
                                                                                                                                                            var391,
                                                                                                                                                            1820439381
                                                                                                                                                         );
                                                                                                                                                         break;
                                                                                                                                                      case 1384440602:
                                                                                                                                                         var391 = 1911416125
                                                                                                                                                            ^ var391;
                                                                                                                                                         break;
                                                                                                                                                      default:
                                                                                                                                                         throw new IllegalAccessException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                         );
                                                                                                                                                   }
                                                                                                                                                }

                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != -571749647
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   do {
                                                                                                                                                      while (
                                                                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                               var391
                                                                                                                                                            )
                                                                                                                                                            != -571749647
                                                                                                                                                      ) {
                                                                                                                                                      }
                                                                                                                                                   } while (
                                                                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var391
                                                                                                                                                         )
                                                                                                                                                         != (
                                                                                                                                                            872975840
                                                                                                                                                               ^ var391
                                                                                                                                                         )
                                                                                                                                                   );

                                                                                                                                                   int var458 = 583543015
                                                                                                                                                      ^ var391;
                                                                                                                                                   throw new IllegalAccessException(
                                                                                                                                                      "double"
                                                                                                                                                   );
                                                                                                                                                }

                                                                                                                                                var391 = 2068583920
                                                                                                                                                   ^ var391;
                                                                                                                                                break label1459;
                                                                                                                                             case 442181325:
                                                                                                                                                break;
                                                                                                                                             case 1954964230:
                                                                                                                                             default:
                                                                                                                                                break label1735;
                                                                                                                                          }
                                                                                                                                       }
                                                                                                                                    } else {
                                                                                                                                       var391 ^= 1770239628;
                                                                                                                                       long var194 = this.f1286;
                                                                                                                                       long var201;
                                                                                                                                       long var562;
                                                                                                                                       if ((
                                                                                                                                             (
                                                                                                                                                      var562 = var194
                                                                                                                                                         - 0L
                                                                                                                                                   )
                                                                                                                                                   == 0L
                                                                                                                                                ? 0
                                                                                                                                                : (
                                                                                                                                                   var562 < 0L
                                                                                                                                                      ? -1
                                                                                                                                                      : 1
                                                                                                                                                )
                                                                                                                                          )
                                                                                                                                          > (227997296 ^ var391)
                                                                                                                                          )
                                                                                                                                        {
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 1823978368) {
                                                                                                                                             break label1735;
                                                                                                                                          }

                                                                                                                                          var391 = 1197277663
                                                                                                                                             ^ var391;
                                                                                                                                          var201 = this.f1286;
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 1449115002) {
                                                                                                                                             break label1736;
                                                                                                                                          }

                                                                                                                                          var391 = m1079(
                                                                                                                                             var391, 300029462
                                                                                                                                          );

                                                                                                                                          try {
                                                                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != 10583679) {
                                                                                                                                                throw null;
                                                                                                                                             }

                                                                                                                                             throw new RuntimeException();
                                                                                                                                          } catch (RuntimeException var367) {
                                                                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                var391
                                                                                                                                             )) {
                                                                                                                                                case -1704035295:
                                                                                                                                                   var391 = 1567799327
                                                                                                                                                      ^ var391;
                                                                                                                                                   break;
                                                                                                                                                case -649130550:
                                                                                                                                                   var391 = 890672674
                                                                                                                                                      ^ var391;
                                                                                                                                                   break;
                                                                                                                                                default:
                                                                                                                                                   throw new RuntimeException(
                                                                                                                                                      "Error in hash"
                                                                                                                                                   );
                                                                                                                                             }
                                                                                                                                          }

                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 1912323291) {
                                                                                                                                             break label1710;
                                                                                                                                          }

                                                                                                                                          var391 = 1608281539
                                                                                                                                             ^ var391;
                                                                                                                                       } else {
                                                                                                                                          label1657:
                                                                                                                                          while (true) {
                                                                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                var391
                                                                                                                                             )) {
                                                                                                                                                case 173306095:
                                                                                                                                                   var391 ^= 1061352162;
                                                                                                                                                case 464202195:
                                                                                                                                                   break label1657;
                                                                                                                                                case 1039097829:
                                                                                                                                                default:
                                                                                                                                                   break label1714;
                                                                                                                                                case 1545872445:
                                                                                                                                             }
                                                                                                                                          }

                                                                                                                                          var201 = this.f1275
                                                                                                                                             .getValue()
                                                                                                                                             .longValue();
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != -1767889775) {
                                                                                                                                             break label1715;
                                                                                                                                          }

                                                                                                                                          var391 = 53944010
                                                                                                                                             ^ var391;
                                                                                                                                       }

                                                                                                                                       var356 = var201;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -1894198591) {
                                                                                                                                          do {
                                                                                                                                             while (
                                                                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != -1894198591
                                                                                                                                             ) {
                                                                                                                                             }
                                                                                                                                          } while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                   737791022
                                                                                                                                                      ^ var391
                                                                                                                                                )
                                                                                                                                          );

                                                                                                                                          int var531 = 905930863
                                                                                                                                             ^ var391;
                                                                                                                                          throw new IOException(
                                                                                                                                             "double"
                                                                                                                                          );
                                                                                                                                       }

                                                                                                                                       var391 = 1897035510
                                                                                                                                          ^ var391;
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 C311 var106 = this.f1284;
                                                                                                                                 if (var106.hasTimeElapsed(
                                                                                                                                       var356
                                                                                                                                    )
                                                                                                                                    == (1089563822 ^ var391)) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       == 126575986) {
                                                                                                                                       int var530 = 357879183
                                                                                                                                          ^ var391;
                                                                                                                                       return;
                                                                                                                                    }

                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 126575986
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != (
                                                                                                                                             1132776626
                                                                                                                                                ^ var391
                                                                                                                                          )
                                                                                                                                    );

                                                                                                                                    int var529 = 11652544
                                                                                                                                       ^ var391;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }

                                                                                                                                 var391 = 1462598066 ^ var391;
                                                                                                                                 this.f1284.reset();
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != -1092572960) {
                                                                                                                                    break label1716;
                                                                                                                                 }

                                                                                                                                 var391 = 131998123 ^ var391;
                                                                                                                                 if (var354.isEmpty()
                                                                                                                                    != (268580023 ^ var391)) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       == -2146327112) {
                                                                                                                                       var391 = 557158634
                                                                                                                                          ^ var391;
                                                                                                                                       if (this.f1279
                                                                                                                                             .isEnabled()
                                                                                                                                          != (
                                                                                                                                             825730141 ^ var391
                                                                                                                                          )) {
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != -1984093463) {
                                                                                                                                             do {
                                                                                                                                                while (
                                                                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      != -1984093463
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                             } while (
                                                                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != (
                                                                                                                                                      1312300101
                                                                                                                                                         ^ var391
                                                                                                                                                   )
                                                                                                                                             );

                                                                                                                                             int var519 = 838686231
                                                                                                                                                ^ var391;
                                                                                                                                             throw new IllegalAccessException(
                                                                                                                                                "double"
                                                                                                                                             );
                                                                                                                                          }

                                                                                                                                          var391 = 1079307598
                                                                                                                                             ^ var391;
                                                                                                                                          stealing = (boolean)((byte)(
                                                                                                                                             1902332179
                                                                                                                                                ^ var391
                                                                                                                                          ));
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != -1961211749) {
                                                                                                                                             break label1733;
                                                                                                                                          }

                                                                                                                                          var391 = 929141215
                                                                                                                                             ^ var391;
                                                                                                                                          mc.thePlayer
                                                                                                                                             .closeScreen();
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 806798946) {
                                                                                                                                             break label1734;
                                                                                                                                          }

                                                                                                                                          var391 = 1798692393
                                                                                                                                             ^ var391;
                                                                                                                                       } else {
                                                                                                                                          label1367:
                                                                                                                                          while (true) {
                                                                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                var391
                                                                                                                                             )) {
                                                                                                                                                case 257687363:
                                                                                                                                                   var391 ^= 469803704;
                                                                                                                                                   break label1367;
                                                                                                                                                case 826492736:
                                                                                                                                                   break;
                                                                                                                                                case 1018036520:
                                                                                                                                                default:
                                                                                                                                                   break label1731;
                                                                                                                                                case 1241317620:
                                                                                                                                                   break label1367;
                                                                                                                                             }
                                                                                                                                          }
                                                                                                                                       }

                                                                                                                                       byte var244 = (byte)(
                                                                                                                                          758580964 ^ var391
                                                                                                                                       );
                                                                                                                                       this.f1285 = (boolean)var244;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 1773680425) {
                                                                                                                                          break label1909;
                                                                                                                                       }

                                                                                                                                       var391 = 1385014146
                                                                                                                                          ^ var391;
                                                                                                                                       this.f1286 = 0L;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          == -36361413) {
                                                                                                                                          int var524 = 773394771
                                                                                                                                             ^ var391;
                                                                                                                                          return;
                                                                                                                                       }
                                                                                                                                       break label1726;
                                                                                                                                    }
                                                                                                                                    break label1724;
                                                                                                                                 }

                                                                                                                                 label1647:
                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var391
                                                                                                                                    )) {
                                                                                                                                       case 251942432:
                                                                                                                                          var391 ^= 743883530;
                                                                                                                                          break label1647;
                                                                                                                                       case 902010536:
                                                                                                                                       default:
                                                                                                                                          break label1717;
                                                                                                                                       case 1121248106:
                                                                                                                                          break;
                                                                                                                                       case 1322753303:
                                                                                                                                          break label1647;
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 byte var229 = (byte)(
                                                                                                                                    1012201405 ^ var391
                                                                                                                                 );
                                                                                                                                 this.f1285 = (boolean)var229;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != -492323351) {
                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != -492323351
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != (
                                                                                                                                             458418558 ^ var391
                                                                                                                                          )
                                                                                                                                    );

                                                                                                                                    int var511 = 23612462
                                                                                                                                       ^ var391;
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }

                                                                                                                                 var391 = 1198443210 ^ var391;
                                                                                                                                 stealing = (boolean)((byte)(
                                                                                                                                    2067414390 ^ var391
                                                                                                                                 ));
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != -640554053) {
                                                                                                                                    break label1911;
                                                                                                                                 }

                                                                                                                                 var391 = 895289895 ^ var391;
                                                                                                                                 int var359 = (byte)(
                                                                                                                                    -1315387217 ^ var391
                                                                                                                                 );
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != 1933163138) {
                                                                                                                                    break label1719;
                                                                                                                                 }

                                                                                                                                 var391 = 1998354136 ^ var391;
                                                                                                                                 double var16 = Double.NEGATIVE_INFINITY;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    == -874902463) {
                                                                                                                                    var391 = 1284034642
                                                                                                                                       ^ var391;
                                                                                                                                    Iterator var18 = var354.iterator();
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != -1348694317) {
                                                                                                                                       break label1714;
                                                                                                                                    }

                                                                                                                                    var391 = 912716800 ^ var391;

                                                                                                                                    label1640:
                                                                                                                                    while (
                                                                                                                                       var18.hasNext()
                                                                                                                                          != (
                                                                                                                                             1133864410
                                                                                                                                                ^ var391
                                                                                                                                          )
                                                                                                                                    ) {
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 480980690) {
                                                                                                                                          break label1711;
                                                                                                                                       }

                                                                                                                                       var391 = 1351160774
                                                                                                                                          ^ var391;
                                                                                                                                       int var19 = (Integer)var18.next();
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -1729908512) {
                                                                                                                                          break label1582;
                                                                                                                                       }

                                                                                                                                       var391 = 660220652
                                                                                                                                          ^ var391;
                                                                                                                                       ItemStack var20 = var353.getStackInSlot(
                                                                                                                                          var19
                                                                                                                                       );
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -1573722239) {
                                                                                                                                          break label1726;
                                                                                                                                       }

                                                                                                                                       var391 = 1914618886
                                                                                                                                          ^ var391;
                                                                                                                                       if (var20 == null) {
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 851756978) {
                                                                                                                                             break label1730;
                                                                                                                                          }

                                                                                                                                          var391 = 1308458289
                                                                                                                                             ^ var391;
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 1563373112) {
                                                                                                                                             break label1714;
                                                                                                                                          }

                                                                                                                                          var391 = 2035314743
                                                                                                                                             ^ var391;

                                                                                                                                          try {
                                                                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != 247177332) {
                                                                                                                                                throw null;
                                                                                                                                             }

                                                                                                                                             throw new IOException();
                                                                                                                                          } catch (IOException var376) {
                                                                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                var391
                                                                                                                                             )) {
                                                                                                                                                case -1750290557:
                                                                                                                                                   var391 = 126771171
                                                                                                                                                      ^ var391;
                                                                                                                                                   break;
                                                                                                                                                case -628627238:
                                                                                                                                                   var391 = m1079(
                                                                                                                                                      var391,
                                                                                                                                                      774584072
                                                                                                                                                   );
                                                                                                                                                   break;
                                                                                                                                                default:
                                                                                                                                                   throw new IllegalAccessException(
                                                                                                                                                      "Error in hash"
                                                                                                                                                   );
                                                                                                                                             }

                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != -1411493733) {
                                                                                                                                                break label1709;
                                                                                                                                             }

                                                                                                                                             var391 = 921612233
                                                                                                                                                ^ var391;
                                                                                                                                          }
                                                                                                                                       } else {
                                                                                                                                          var391 = m1079(
                                                                                                                                             var391, 346266754
                                                                                                                                          );
                                                                                                                                          if (this.f1280
                                                                                                                                                .isEnabled()
                                                                                                                                             != (
                                                                                                                                                1392182388
                                                                                                                                                   ^ var391
                                                                                                                                             )) {
                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != -1747442782) {
                                                                                                                                                break label1716;
                                                                                                                                             }

                                                                                                                                             var391 = 1051781305
                                                                                                                                                ^ var391;
                                                                                                                                             if (this.m1066(
                                                                                                                                                   var20
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                   1816915149
                                                                                                                                                      ^ var391
                                                                                                                                                )) {
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != 1650419307
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   do {
                                                                                                                                                      while (
                                                                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                               var391
                                                                                                                                                            )
                                                                                                                                                            != 1650419307
                                                                                                                                                      ) {
                                                                                                                                                      }
                                                                                                                                                   } while (
                                                                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var391
                                                                                                                                                         )
                                                                                                                                                         != (
                                                                                                                                                            2056747519
                                                                                                                                                               ^ var391
                                                                                                                                                         )
                                                                                                                                                   );

                                                                                                                                                   int var465 = 1466726533
                                                                                                                                                      ^ var391;
                                                                                                                                                   throw new IllegalAccessException(
                                                                                                                                                      "double"
                                                                                                                                                   );
                                                                                                                                                }

                                                                                                                                                var391 = 706831014
                                                                                                                                                   ^ var391;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != 861172570
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label1729;
                                                                                                                                                }

                                                                                                                                                var391 = m1079(
                                                                                                                                                   var391,
                                                                                                                                                   1386765961
                                                                                                                                                );

                                                                                                                                                try {
                                                                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      != 137977975
                                                                                                                                                      )
                                                                                                                                                    {
                                                                                                                                                      throw null;
                                                                                                                                                   }

                                                                                                                                                   throw new IOException();
                                                                                                                                                } catch (IOException var374) {
                                                                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                      var391
                                                                                                                                                   )) {
                                                                                                                                                      case -1508473072:
                                                                                                                                                         var391 = 1208435773
                                                                                                                                                            ^ var391;
                                                                                                                                                         break;
                                                                                                                                                      case -1166034590:
                                                                                                                                                         var391 = 193618931
                                                                                                                                                            ^ var391;
                                                                                                                                                         break;
                                                                                                                                                      default:
                                                                                                                                                         throw new RuntimeException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                         );
                                                                                                                                                   }

                                                                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      != -433281286
                                                                                                                                                      )
                                                                                                                                                    {
                                                                                                                                                      break label1908;
                                                                                                                                                   }

                                                                                                                                                   var391 = m1079(
                                                                                                                                                      var391,
                                                                                                                                                      525398277
                                                                                                                                                   );
                                                                                                                                                   continue;
                                                                                                                                                }
                                                                                                                                             }

                                                                                                                                             var391 = m1079(
                                                                                                                                                var391,
                                                                                                                                                1309873337
                                                                                                                                             );
                                                                                                                                          } else {
                                                                                                                                             var391 = m1079(
                                                                                                                                                var391,
                                                                                                                                                1889795072
                                                                                                                                             );
                                                                                                                                          }

                                                                                                                                          double var21 = this.m1067(
                                                                                                                                             var20
                                                                                                                                          );
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 315081633) {
                                                                                                                                             break label1582;
                                                                                                                                          }

                                                                                                                                          var391 = 987508565
                                                                                                                                             ^ var391;
                                                                                                                                          double var564;
                                                                                                                                          if ((
                                                                                                                                                (
                                                                                                                                                         var564 = var21
                                                                                                                                                            - var16
                                                                                                                                                      )
                                                                                                                                                      == 0.0
                                                                                                                                                   ? 0
                                                                                                                                                   : (
                                                                                                                                                      var564
                                                                                                                                                            < 0.0
                                                                                                                                                         ? -1
                                                                                                                                                         : 1
                                                                                                                                                   )
                                                                                                                                             )
                                                                                                                                             > (
                                                                                                                                                411359009
                                                                                                                                                   ^ var391
                                                                                                                                             )) {
                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != -1004095224) {
                                                                                                                                                break label1727;
                                                                                                                                             }

                                                                                                                                             var391 = 921850399
                                                                                                                                                ^ var391;
                                                                                                                                             var16 = var21;
                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != 1941187057) {
                                                                                                                                                break label1714;
                                                                                                                                             }

                                                                                                                                             var391 = 354263624
                                                                                                                                                ^ var391;
                                                                                                                                             var359 = var19;
                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != -614909007) {
                                                                                                                                                break label1728;
                                                                                                                                             }

                                                                                                                                             var391 = 1786435644
                                                                                                                                                ^ var391;
                                                                                                                                          } else {
                                                                                                                                             var391 = m1079(
                                                                                                                                                var391,
                                                                                                                                                1234511979
                                                                                                                                             );
                                                                                                                                          }

                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != -2003830190) {
                                                                                                                                             do {
                                                                                                                                                while (
                                                                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      != -2003830190
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                             } while (
                                                                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != (
                                                                                                                                                      695577567
                                                                                                                                                         ^ var391
                                                                                                                                                   )
                                                                                                                                             );

                                                                                                                                             int var473 = 645551667
                                                                                                                                                ^ var391;
                                                                                                                                             throw new IOException(
                                                                                                                                                "double"
                                                                                                                                             );
                                                                                                                                          }

                                                                                                                                          label1528:
                                                                                                                                          while (true) {
                                                                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                var391
                                                                                                                                             )) {
                                                                                                                                                case 219320206:
                                                                                                                                                   var391 ^= 1297090349;
                                                                                                                                                   break label1528;
                                                                                                                                                case 1288959183:
                                                                                                                                                   break;
                                                                                                                                                case 1364843095:
                                                                                                                                                default:
                                                                                                                                                   break label1712;
                                                                                                                                                case 1585860331:
                                                                                                                                                   break label1528;
                                                                                                                                             }
                                                                                                                                          }

                                                                                                                                          try {
                                                                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != 113233158) {
                                                                                                                                                throw null;
                                                                                                                                             }

                                                                                                                                             throw new IOException();
                                                                                                                                          } catch (IOException var375) {
                                                                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                var391
                                                                                                                                             )) {
                                                                                                                                                case -502283464:
                                                                                                                                                   var391 = 1981759762
                                                                                                                                                      ^ var391;
                                                                                                                                                   break;
                                                                                                                                                case 1434500040:
                                                                                                                                                   var391 = 1626254860
                                                                                                                                                      ^ var391;
                                                                                                                                                   break;
                                                                                                                                                default:
                                                                                                                                                   throw new IOException(
                                                                                                                                                      "Error in hash"
                                                                                                                                                   );
                                                                                                                                             }

                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != 1391840171) {
                                                                                                                                                break label1711;
                                                                                                                                             }

                                                                                                                                             while (true) {
                                                                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                   var391
                                                                                                                                                )) {
                                                                                                                                                   case 236449036:
                                                                                                                                                      var391 ^= 701226159;
                                                                                                                                                      continue label1640;
                                                                                                                                                   case 319145500:
                                                                                                                                                   default:
                                                                                                                                                      break label1908;
                                                                                                                                                   case 1605769550:
                                                                                                                                                      break;
                                                                                                                                                   case 1727048291:
                                                                                                                                                      continue label1640;
                                                                                                                                                }
                                                                                                                                             }
                                                                                                                                          }
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    var391 = m1079(
                                                                                                                                       var391, 1299008549
                                                                                                                                    );
                                                                                                                                    byte var233 = (byte)(
                                                                                                                                       -251144704 ^ var391
                                                                                                                                    );
                                                                                                                                    if (var359 != var233) {
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 2009157624) {
                                                                                                                                          break;
                                                                                                                                       }

                                                                                                                                       var391 = 1733685258
                                                                                                                                          ^ var391;
                                                                                                                                       if (this.m1070()
                                                                                                                                          == (
                                                                                                                                             1773001205
                                                                                                                                                ^ var391
                                                                                                                                          )) {
                                                                                                                                          while (true) {
                                                                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                var391
                                                                                                                                             )) {
                                                                                                                                                case 213958631:
                                                                                                                                                   var391 ^= 191223180;
                                                                                                                                                case 275497862:
                                                                                                                                                   PlayerControllerMP var146 = mc.playerController;
                                                                                                                                                   int var235 = var352.windowId;
                                                                                                                                                   byte var288 = (byte)(
                                                                                                                                                      1657277561
                                                                                                                                                         ^ var391
                                                                                                                                                   );
                                                                                                                                                   byte var317 = (byte)(
                                                                                                                                                      1657277560
                                                                                                                                                         ^ var391
                                                                                                                                                   );
                                                                                                                                                   EntityPlayerSP var322 = mc.thePlayer;
                                                                                                                                                   var146.windowClick(
                                                                                                                                                      var235,
                                                                                                                                                      var359,
                                                                                                                                                      var288,
                                                                                                                                                      var317,
                                                                                                                                                      var322
                                                                                                                                                   );
                                                                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      != 373318603
                                                                                                                                                      )
                                                                                                                                                    {
                                                                                                                                                      while (true) {
                                                                                                                                                         while (
                                                                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                                  var391
                                                                                                                                                               )
                                                                                                                                                               != 373318603
                                                                                                                                                         ) {
                                                                                                                                                         }

                                                                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                               var391
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                               2064641555
                                                                                                                                                                  ^ var391
                                                                                                                                                            )) {
                                                                                                                                                            int var484 = 951366589
                                                                                                                                                               ^ var391;
                                                                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                                     var391
                                                                                                                                                                  )
                                                                                                                                                                  == -840823343
                                                                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                                     var391
                                                                                                                                                                  )
                                                                                                                                                                  == (
                                                                                                                                                                     1518798232
                                                                                                                                                                        ^ var391
                                                                                                                                                                  )
                                                                                                                                                               )
                                                                                                                                                             {
                                                                                                                                                               var484 = 1902362944
                                                                                                                                                                  ^ var391;
                                                                                                                                                               throw new IllegalAccessException(
                                                                                                                                                                  "double"
                                                                                                                                                               );
                                                                                                                                                            }
                                                                                                                                                         }
                                                                                                                                                      }
                                                                                                                                                   }

                                                                                                                                                   var391 = 2004250950
                                                                                                                                                      ^ var391;
                                                                                                                                                   long var360 = this.f1275
                                                                                                                                                      .getValue()
                                                                                                                                                      .longValue();
                                                                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      != -1376523784
                                                                                                                                                      )
                                                                                                                                                    {
                                                                                                                                                      break label1721;
                                                                                                                                                   }

                                                                                                                                                   var391 = 711282799
                                                                                                                                                      ^ var391;
                                                                                                                                                   float var156 = this.f1278
                                                                                                                                                      .getValue()
                                                                                                                                                      .floatValue();
                                                                                                                                                   float var563;
                                                                                                                                                   if ((
                                                                                                                                                         (
                                                                                                                                                                  var563 = var156
                                                                                                                                                                     - 0.0F
                                                                                                                                                               )
                                                                                                                                                               == 0.0F
                                                                                                                                                            ? 0
                                                                                                                                                            : (
                                                                                                                                                               var563
                                                                                                                                                                     < 0.0F
                                                                                                                                                                  ? -1
                                                                                                                                                                  : 1
                                                                                                                                                            )
                                                                                                                                                      )
                                                                                                                                                      > (
                                                                                                                                                         1071328592
                                                                                                                                                            ^ var391
                                                                                                                                                      )) {
                                                                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var391
                                                                                                                                                         )
                                                                                                                                                         != -19305855
                                                                                                                                                         )
                                                                                                                                                       {
                                                                                                                                                         do {
                                                                                                                                                            while (
                                                                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                                     var391
                                                                                                                                                                  )
                                                                                                                                                                  != -19305855
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                         } while (
                                                                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                                  var391
                                                                                                                                                               )
                                                                                                                                                               != (
                                                                                                                                                                  883800489
                                                                                                                                                                     ^ var391
                                                                                                                                                               )
                                                                                                                                                         );

                                                                                                                                                         int var482 = 1366299607
                                                                                                                                                            ^ var391;
                                                                                                                                                         throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                         );
                                                                                                                                                      }

                                                                                                                                                      var391 = 1277232783
                                                                                                                                                         ^ var391;
                                                                                                                                                      float var362 = this.f1278
                                                                                                                                                         .getValue()
                                                                                                                                                         .floatValue();
                                                                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var391
                                                                                                                                                         )
                                                                                                                                                         != -1613668613
                                                                                                                                                         )
                                                                                                                                                       {
                                                                                                                                                         break label1724;
                                                                                                                                                      }

                                                                                                                                                      var391 = 1198994317
                                                                                                                                                         ^ var391;
                                                                                                                                                      ThreadLocalRandom var162 = ThreadLocalRandom.current();
                                                                                                                                                      double var238 = var362;
                                                                                                                                                      double var290 = var362;
                                                                                                                                                      float var363 = (float)var162.nextDouble(
                                                                                                                                                         var238,
                                                                                                                                                         var290
                                                                                                                                                      );
                                                                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var391
                                                                                                                                                         )
                                                                                                                                                         != -1536638319
                                                                                                                                                         )
                                                                                                                                                       {
                                                                                                                                                         break label1725;
                                                                                                                                                      }

                                                                                                                                                      var391 = 1902751250
                                                                                                                                                         ^ var391;
                                                                                                                                                      long var319 = (long)var363;
                                                                                                                                                      long var280 = var360
                                                                                                                                                         + var319;
                                                                                                                                                      var360 = Math.max(
                                                                                                                                                         0L,
                                                                                                                                                         var280
                                                                                                                                                      );
                                                                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var391
                                                                                                                                                         )
                                                                                                                                                         != 790999554
                                                                                                                                                         )
                                                                                                                                                       {
                                                                                                                                                         break label1800;
                                                                                                                                                      }

                                                                                                                                                      var391 = 448422825
                                                                                                                                                         ^ var391;
                                                                                                                                                   } else {
                                                                                                                                                      var391 = 1619392697
                                                                                                                                                         ^ var391;
                                                                                                                                                   }

                                                                                                                                                   this.f1286 = var360;
                                                                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      == -84496566
                                                                                                                                                      )
                                                                                                                                                    {
                                                                                                                                                      int var483 = 486993955
                                                                                                                                                         ^ var391;
                                                                                                                                                      return;
                                                                                                                                                   }
                                                                                                                                                   break label1710;
                                                                                                                                                case 662319592:
                                                                                                                                                default:
                                                                                                                                                   break label1719;
                                                                                                                                                case 1304581290:
                                                                                                                                             }
                                                                                                                                          }
                                                                                                                                       }

                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 1299107755) {
                                                                                                                                          do {
                                                                                                                                             while (
                                                                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   != 1299107755
                                                                                                                                             ) {
                                                                                                                                             }
                                                                                                                                          } while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                   256131285
                                                                                                                                                      ^ var391
                                                                                                                                                )
                                                                                                                                          );

                                                                                                                                          int var478 = 245847723
                                                                                                                                             ^ var391;
                                                                                                                                          throw new IllegalAccessException(
                                                                                                                                             "double"
                                                                                                                                          );
                                                                                                                                       }

                                                                                                                                       var391 = 1069071527
                                                                                                                                          ^ var391;
                                                                                                                                    } else {
                                                                                                                                       var391 = m1079(
                                                                                                                                          var391, 1491946669
                                                                                                                                       );
                                                                                                                                    }

                                                                                                                                    if (this.f1279.isEnabled()
                                                                                                                                       != (1444242770 ^ var391)
                                                                                                                                       )
                                                                                                                                     {
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -1330959726) {
                                                                                                                                          break label1721;
                                                                                                                                       }

                                                                                                                                       var391 = 1715663999
                                                                                                                                          ^ var391;
                                                                                                                                       stealing = (boolean)((byte)(
                                                                                                                                          811045165 ^ var391
                                                                                                                                       ));
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -2101573271) {
                                                                                                                                          break label1722;
                                                                                                                                       }

                                                                                                                                       var391 = 1748706219
                                                                                                                                          ^ var391;
                                                                                                                                       mc.thePlayer
                                                                                                                                          .closeScreen();
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != -1016753102) {
                                                                                                                                          break label1910;
                                                                                                                                       }

                                                                                                                                       var391 = 465021790
                                                                                                                                          ^ var391;
                                                                                                                                    } else {
                                                                                                                                       var391 = m1079(
                                                                                                                                          var391, 365853834
                                                                                                                                       );
                                                                                                                                    }

                                                                                                                                    this.f1286 = 0L;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       == 517525186) {
                                                                                                                                       int var503 = 1460498635
                                                                                                                                          ^ var391;
                                                                                                                                       return;
                                                                                                                                    }
                                                                                                                                    break label1720;
                                                                                                                                 }
                                                                                                                                 break;
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != 489682371) {
                                                                                                                                 break label1736;
                                                                                                                              }

                                                                                                                              var391 = 726368316 ^ var391;
                                                                                                                              ItemStack var358 = var353.getStackInSlot(
                                                                                                                                 var355
                                                                                                                              );
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != 1198781474) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != 1198781474
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       != (897444195 ^ var391)
                                                                                                                                 );

                                                                                                                                 int var452 = 773547626
                                                                                                                                    ^ var391;
                                                                                                                                 throw new RuntimeException(
                                                                                                                                    "double"
                                                                                                                                 );
                                                                                                                              }

                                                                                                                              var391 = 1764401356 ^ var391;
                                                                                                                              if (var358 != null) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != 237433409) {
                                                                                                                                    while (true) {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 237433409
                                                                                                                                       ) {
                                                                                                                                       }

                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          == (
                                                                                                                                             219797525 ^ var391
                                                                                                                                          )) {
                                                                                                                                          int var445 = 414575227
                                                                                                                                             ^ var391;
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                == -1508473072
                                                                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                   1734201751
                                                                                                                                                      ^ var391
                                                                                                                                                )) {
                                                                                                                                             var445 = 1573731452
                                                                                                                                                ^ var391;
                                                                                                                                             throw new RuntimeException(
                                                                                                                                                "double"
                                                                                                                                             );
                                                                                                                                          }
                                                                                                                                       }
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 var391 = 1880838675 ^ var391;
                                                                                                                                 Integer var226 = var355;
                                                                                                                                 var354.add(var226);
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != -1896062246) {
                                                                                                                                    while (true) {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != -1896062246
                                                                                                                                       ) {
                                                                                                                                       }

                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          == (
                                                                                                                                             1587831819
                                                                                                                                                ^ var391
                                                                                                                                          )) {
                                                                                                                                          int var441 = 189678679
                                                                                                                                             ^ var391;
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                == -1704035295
                                                                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var391
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                   1213496955
                                                                                                                                                      ^ var391
                                                                                                                                                )) {
                                                                                                                                             var441 = 2117576619
                                                                                                                                                ^ var391;
                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   == 1612859881
                                                                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var391
                                                                                                                                                   )
                                                                                                                                                   == (
                                                                                                                                                      1687894094
                                                                                                                                                         ^ var391
                                                                                                                                                   )) {
                                                                                                                                                var441 = 1286693514
                                                                                                                                                   ^ var391;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      == 1205771074
                                                                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var391
                                                                                                                                                      )
                                                                                                                                                      == (
                                                                                                                                                         2018504640
                                                                                                                                                            ^ var391
                                                                                                                                                      )) {
                                                                                                                                                   var441 = 2024094838
                                                                                                                                                      ^ var391;
                                                                                                                                                   throw new IllegalAccessException(
                                                                                                                                                      "double"
                                                                                                                                                   );
                                                                                                                                                }
                                                                                                                                             }
                                                                                                                                          }
                                                                                                                                       }
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 var391 = 952138752 ^ var391;
                                                                                                                              } else {
                                                                                                                                 var391 = 1222323731 ^ var391;
                                                                                                                              }

                                                                                                                              var355 += 1763700826 ^ var391;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != 1224704731) {
                                                                                                                                 break label1738;
                                                                                                                              }

                                                                                                                              label1422:
                                                                                                                              while (true) {
                                                                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var391
                                                                                                                                 )) {
                                                                                                                                    case 195922095:
                                                                                                                                       var391 ^= 804345280;
                                                                                                                                    case 319829088:
                                                                                                                                       break label1422;
                                                                                                                                    case 1596273540:
                                                                                                                                    default:
                                                                                                                                       break label1722;
                                                                                                                                    case 1776751000:
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              try {
                                                                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != 158213682) {
                                                                                                                                    throw null;
                                                                                                                                 }

                                                                                                                                 throw new IllegalAccessException();
                                                                                                                              } catch (IllegalAccessException var373) {
                                                                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                    var391
                                                                                                                                 )) {
                                                                                                                                    case -981666470:
                                                                                                                                       var391 = 945908760
                                                                                                                                          ^ var391;
                                                                                                                                       break;
                                                                                                                                    case 930426074:
                                                                                                                                       var391 = 639653672
                                                                                                                                          ^ var391;
                                                                                                                                       break;
                                                                                                                                    default:
                                                                                                                                       throw new IllegalAccessException(
                                                                                                                                          "Error in hash"
                                                                                                                                       );
                                                                                                                                 }

                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    != 108500379) {
                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             != 108500379
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          != (
                                                                                                                                             562528202 ^ var391
                                                                                                                                          )
                                                                                                                                    );

                                                                                                                                    int var448 = 1481261780
                                                                                                                                       ^ var391;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }

                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var391
                                                                                                                                    )) {
                                                                                                                                       case 194025204:
                                                                                                                                          var391 ^= 57347083;
                                                                                                                                          continue label1582;
                                                                                                                                       case 576995686:
                                                                                                                                          break;
                                                                                                                                       case 1867552591:
                                                                                                                                          continue label1582;
                                                                                                                                       case 2080327152:
                                                                                                                                       default:
                                                                                                                                          break label1740;
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              }
                                                                                                                           }
                                                                                                                        }

                                                                                                                        while (true) {
                                                                                                                           while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var391
                                                                                                                                 )
                                                                                                                                 != 2009157624
                                                                                                                           ) {
                                                                                                                           }

                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var391
                                                                                                                              )
                                                                                                                              == (369833035 ^ var391)) {
                                                                                                                              int var486 = 2028244796 ^ var391;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    == 315081633
                                                                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var391
                                                                                                                                    )
                                                                                                                                    == (32964578 ^ var391)) {
                                                                                                                                 var486 = 167814671 ^ var391;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       == -1729908512
                                                                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var391
                                                                                                                                       )
                                                                                                                                       == (557098404 ^ var391)) {
                                                                                                                                    var486 = 1513696222
                                                                                                                                       ^ var391;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          == 1140803696
                                                                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var391
                                                                                                                                          )
                                                                                                                                          == (
                                                                                                                                             1808971191
                                                                                                                                                ^ var391
                                                                                                                                          )) {
                                                                                                                                       var486 = 1878055146
                                                                                                                                          ^ var391;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             == -874902463
                                                                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var391
                                                                                                                                             )
                                                                                                                                             == (
                                                                                                                                                1455782968
                                                                                                                                                   ^ var391
                                                                                                                                             )) {
                                                                                                                                          var486 = 129416434
                                                                                                                                             ^ var391;
                                                                                                                                          throw new RuntimeException(
                                                                                                                                             "double"
                                                                                                                                          );
                                                                                                                                       }
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              }
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }

                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var391
                                                                                                                              )
                                                                                                                              != 790999554
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var391
                                                                                                                           )
                                                                                                                           != (1320876040 ^ var391)
                                                                                                                     );

                                                                                                                     int var479 = 1046830209 ^ var391;
                                                                                                                     throw new IllegalAccessException("double");
                                                                                                                  }

                                                                                                                  while (true) {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var391
                                                                                                                           )
                                                                                                                           != 2047909499
                                                                                                                     ) {
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var391
                                                                                                                        )
                                                                                                                        == (263442570 ^ var391)) {
                                                                                                                        int var559 = 1368678804 ^ var391;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var391
                                                                                                                              )
                                                                                                                              == 1882677242
                                                                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var391
                                                                                                                              )
                                                                                                                              == (1790366756 ^ var391)) {
                                                                                                                           var559 = 121377194 ^ var391;
                                                                                                                           throw new RuntimeException("double");
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               while (true) {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                        != -1498199912
                                                                                                                  ) {
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                     == (1205574668 ^ var391)) {
                                                                                                                     int var474 = 1208393799 ^ var391;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var391
                                                                                                                           )
                                                                                                                           == -1411493733
                                                                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var391
                                                                                                                           )
                                                                                                                           == (362268523 ^ var391)) {
                                                                                                                        var474 = 2238580 ^ var391;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                           "double"
                                                                                                                        );
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            }

                                                                                                            while (true) {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                     != -84496566
                                                                                                               ) {
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                  == (919979129 ^ var391)) {
                                                                                                                  int var542 = 1009025635 ^ var391;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                        == 2002793458
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var391
                                                                                                                        )
                                                                                                                        == (1716654439 ^ var391)) {
                                                                                                                     var542 = 505059579 ^ var391;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var391
                                                                                                                           )
                                                                                                                           == 1912323291
                                                                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var391
                                                                                                                           )
                                                                                                                           == (1251492596 ^ var391)) {
                                                                                                                        var542 = 12862761 ^ var391;
                                                                                                                        throw new IOException("double");
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }

                                                                                                         while (true) {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                  != 1391840171
                                                                                                            ) {
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                               == (799808764 ^ var391)) {
                                                                                                               int var538 = 1942402308 ^ var391;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                     == -1923024597
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                     == (1800789462 ^ var391)) {
                                                                                                                  var538 = 1246472762 ^ var391;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                        == 480980690
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var391
                                                                                                                        )
                                                                                                                        == (1159241750 ^ var391)) {
                                                                                                                     var538 = 645144727 ^ var391;
                                                                                                                     throw new IllegalAccessException("double");
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }

                                                                                                      while (true) {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                               != -1159143589
                                                                                                         ) {
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                            == (1745426829 ^ var391)) {
                                                                                                            int var536 = 1072481722 ^ var391;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                  == -649130550
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                                  == (39007212 ^ var391)) {
                                                                                                               var536 = 1507158747 ^ var391;
                                                                                                               throw new IllegalAccessException("double");
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                            != -981666470
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                         == (2014332697 ^ var391)) {
                                                                                                         int var456 = 1913099109 ^ var391;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                               == 153043139
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                               == (1351370414 ^ var391)) {
                                                                                                            var456 = 2096272359 ^ var391;
                                                                                                            throw new RuntimeException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                while (true) {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1348694317
                                                                                                   ) {
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                      == (1617898468 ^ var391)) {
                                                                                                      int var504 = 1656400712 ^ var391;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                            == 1563373112
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                            == (1754066005 ^ var391)) {
                                                                                                         var504 = 871467082 ^ var391;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                               == 1941187057
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                               == (976005868 ^ var391)) {
                                                                                                            var504 = 1611284011 ^ var391;
                                                                                                            throw new IOException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             while (true) {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1767889775) {
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                   == (973614688 ^ var391)) {
                                                                                                   int var462 = 474067620 ^ var391;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1842387870
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                         == (103270793 ^ var391)) {
                                                                                                      var462 = 1010694888 ^ var391;
                                                                                                      throw new IOException("double");
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          while (true) {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1092572960) {
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                == (257869648 ^ var391)) {
                                                                                                int var527 = 1178722390 ^ var391;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1747442782
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                      == (2145464286 ^ var391)) {
                                                                                                   var527 = 435633891 ^ var391;
                                                                                                   throw new RuntimeException("double");
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1758917974) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != (1897679713 ^ var391)
                                                                                       );

                                                                                       int var464 = 1416910001 ^ var391;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }

                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -640554053) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (146653000 ^ var391)) {
                                                                                          int var509 = 1185760733 ^ var391;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -559943055
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                == (1451204995 ^ var391)) {
                                                                                             var509 = 1255703243 ^ var391;
                                                                                             throw new RuntimeException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 1933163138) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1320962026 ^ var391)) {
                                                                                       int var507 = 342777135 ^ var391;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1750290557
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1603773134 ^ var391)
                                                                                          )
                                                                                        {
                                                                                          var507 = 1402691186 ^ var391;
                                                                                          throw new IOException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 626360027) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (2121895891 ^ var391)) {
                                                                                    int var500 = 1985239410 ^ var391;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 517525186
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (2085282369 ^ var391)) {
                                                                                       var500 = 338193568 ^ var391;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 1434500040
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1712161546 ^ var391)
                                                                                          )
                                                                                        {
                                                                                          var500 = 253633180 ^ var391;
                                                                                          throw new IllegalAccessException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1166034590) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1236449439 ^ var391)) {
                                                                                 int var494 = 2024545681 ^ var391;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1376523784
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (25173981 ^ var391)) {
                                                                                    var494 = 1480793018 ^ var391;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1330959726
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1628234156 ^ var391)) {
                                                                                       var494 = 1125924060 ^ var391;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1927437918
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (197562975 ^ var391)) {
                                                                                          var494 = 788625116 ^ var391;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 314650194
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                == (48788956 ^ var391)) {
                                                                                             var494 = 275753587 ^ var391;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 9745224
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391)
                                                                                                   == (959742532 ^ var391)) {
                                                                                                var494 = 1363499752 ^ var391;
                                                                                                throw new IllegalAccessException("double");
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -2101573271) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != (57339035 ^ var391));

                                                                        int var493 = 1428281924 ^ var391;
                                                                        throw new IllegalAccessException("double");
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1328020845) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (395926962 ^ var391)) {
                                                                           int var491 = 595713674 ^ var391;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1016753102
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (604595556 ^ var391)) {
                                                                              var491 = 1545204828 ^ var391;
                                                                              throw new IllegalAccessException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -2146327112) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1694799042 ^ var391)) {
                                                                        int var512 = 1972197070 ^ var391;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1863548845
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1333132032 ^ var391)) {
                                                                           var512 = 1040708503 ^ var391;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1613668613
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1418671012 ^ var391)) {
                                                                              var512 = 1205331005 ^ var391;
                                                                              throw new IOException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 268684592) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (2125292770 ^ var391)) {
                                                                     int var480 = 1670895845 ^ var391;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1536638319
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (668614466 ^ var391)) {
                                                                        var480 = 2005551827 ^ var391;
                                                                        throw new IOException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -36361413) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (194381863 ^ var391)) {
                                                                  int var521 = 702556475 ^ var391;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -411388256
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (135076253 ^ var391)) {
                                                                     var521 = 1321677862 ^ var391;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1573722239
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1646232848 ^ var391)) {
                                                                        var521 = 733279888 ^ var391;
                                                                        throw new IllegalAccessException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1004095224) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (2146860229 ^ var391)) {
                                                               int var471 = 1551645782 ^ var391;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1323308944
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1276486882 ^ var391)) {
                                                                  var471 = 789911532 ^ var391;
                                                                  throw new RuntimeException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -100636525) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (697483641 ^ var391)) {
                                                            int var466 = 1102781782 ^ var391;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 848779978
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (965950560 ^ var391)) {
                                                               var466 = 994498374 ^ var391;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -614909007
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1200204341 ^ var391)) {
                                                                  var466 = 1537817256 ^ var391;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 2095818840
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (31676778 ^ var391)) {
                                                                     var466 = 1986915483 ^ var391;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1658554365
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (328182034 ^ var391)) {
                                                                        var466 = 95118779 ^ var391;
                                                                        throw new IOException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -628627238) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1179779547 ^ var391)) {
                                                         int var545 = 1860307636 ^ var391;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -124252718
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1805083325 ^ var391)) {
                                                            var545 = 477951167 ^ var391;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1207833285
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1342347281 ^ var391)) {
                                                               var545 = 1282628664 ^ var391;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 861172570
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1001066466 ^ var391)) {
                                                                  var545 = 561738451 ^ var391;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 1321120659) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1749387379 ^ var391)) {
                                                      int var476 = 1689646273 ^ var391;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 851756978
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1464971996 ^ var391)) {
                                                         var476 = 659714101 ^ var391;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 1183245379) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != (612590628 ^ var391));

                                             int var520 = 809411695 ^ var391;
                                             throw new IOException("double");
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 1773680425) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1466067582 ^ var391)) {
                                                int var525 = 1309545502 ^ var391;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1765288496
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (13515099 ^ var391)) {
                                                   var525 = 1125336239 ^ var391;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1961211749) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1428370077 ^ var391)) {
                                             int var517 = 769000788 ^ var391;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1547558672
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (472032302 ^ var391)) {
                                                var517 = 889634542 ^ var391;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 1585292976) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1691690493 ^ var391)) {
                                          int var515 = 261637697 ^ var391;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 806798946
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1753884610 ^ var391)) {
                                             var515 = 1169925005 ^ var391;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 1823978368) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1160628134 ^ var391)) {
                                       int var534 = 179837555 ^ var391;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 548014051
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1032794262 ^ var391)) {
                                          var534 = 759748551 ^ var391;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 1449115002) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (924935681 ^ var391)) {
                                    int var532 = 796043684 ^ var391;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 489682371
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (556973621 ^ var391)) {
                                       var532 = 2055012868 ^ var391;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1505856967) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1465304166 ^ var391)) {
                                 int var453 = 54015057 ^ var391;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 998536521
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (473295027 ^ var391)) {
                                    var453 = 166312006 ^ var391;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1985878943) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (438554003 ^ var391)) {
                              int var449 = 771981848 ^ var391;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 387050513 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (2001646503 ^ var391)) {
                                 var449 = 83753591 ^ var391;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 1224704731
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (193093025 ^ var391)) {
                                    var449 = 1890981732 ^ var391;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 1384440602) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1852670603 ^ var391)) {
                           int var549 = 2045752253 ^ var391;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 377072034 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (603949164 ^ var391)) {
                              var549 = 2145512831 ^ var391;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -227928390 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (183390478 ^ var391)) {
                                 var549 = 1736418219 ^ var391;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -1964828000) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != (377483084 ^ var391));

                  int var447 = 1690660763 ^ var391;
                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 1561185912) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1735801486 ^ var391)) {
                     int var552 = 1683230216 ^ var391;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 1623997089 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1329996990 ^ var391)) {
                        var552 = 361967328 ^ var391;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -1176088486 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (775585475 ^ var391)) {
                           var552 = 1399306000 ^ var391;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -433281286 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (256891281 ^ var391)) {
                              var552 = 1274822415 ^ var391;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != -872417285) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != (1373817679 ^ var391));

            int var430 = 7622790 ^ var391;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 903501328) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1619844921 ^ var391)) {
               int var10000 = 1740098723 ^ var391;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == -485678696 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1630260046 ^ var391)) {
                  var10000 = 68266112 ^ var391;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) != 1744275611) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (131148562 ^ var391)) {
            int var433 = 930438302 ^ var391;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == 390564507 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var391) == (1788557051 ^ var391)) {
               var433 = 353131310 ^ var391;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private boolean m1066(ItemStack var1) {
      int var85;
      label484: {
         label529: {
            label482: {
               label481: {
                  label541: {
                     label530: {
                        label477: {
                           label476: {
                              label531: {
                                 label532: {
                                    label533: {
                                       label505: {
                                          var85 = 2024982906;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -980005933) {
                                             var85 = 1852086646;
                                             if (var1 == null) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 1931791283) {
                                                   return true;
                                                }
                                                break label477;
                                             }

                                             var85 = 732957350;
                                             int var5 = 0;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1568691505) {
                                                break label505;
                                             }

                                             var85 = 203039808;

                                             while (true) {
                                                byte var3 = (byte)(203039853 ^ var85);
                                                if (var5 >= var3) {
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85)) {
                                                         case 124955174:
                                                            var85 ^= 891437658;
                                                            return (boolean)((byte)(959997466 ^ var85));
                                                         case 225805274:
                                                            return (boolean)((byte)(959997466 ^ var85));
                                                         case 619738272:
                                                            break;
                                                         case 2121180337:
                                                         default:
                                                            break label533;
                                                      }
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1624318464) {
                                                   break label532;
                                                }

                                                var85 = 1558355973 ^ var85;
                                                Container var15 = mc.thePlayer.inventoryContainer;
                                                ItemStack var6 = var15.getSlot(var5).getStack();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -2017189334) {
                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -2017189334) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (822720440 ^ var85)) {
                                                         int var114 = 1663553878 ^ var85;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 2055862779
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (126522483 ^ var85)) {
                                                            var114 = 811708890 ^ var85;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                var85 = 282832746 ^ var85;
                                                if (var6 == null) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 18438522) {
                                                      break label476;
                                                   }

                                                   var85 ^= 634602608;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 797145851) {
                                                      break label481;
                                                   }

                                                   var85 = m1079(var85, 787613872);

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85) != 22340189) {
                                                         throw null;
                                                      }

                                                      throw new IOException();
                                                   } catch (IOException var80) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var85)) {
                                                         case -1450042960:
                                                            var85 = 1052753378 ^ var85;
                                                            break;
                                                         case 1477656442:
                                                            var85 = m1079(var85, 1620023611);
                                                            break;
                                                         default:
                                                            throw new IllegalAccessException("Error in hash");
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1550841505) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1550841505) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != (2103198113 ^ var85));

                                                         int var10000 = 1764166666 ^ var85;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }

                                                   label357:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85)) {
                                                         case 73610807:
                                                            var85 ^= 274449483;
                                                            break label357;
                                                         case 573886733:
                                                         default:
                                                            break label529;
                                                         case 862963357:
                                                            break label357;
                                                         case 1236439786:
                                                      }
                                                   }
                                                } else {
                                                   label463:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85)) {
                                                         case 87487057:
                                                         default:
                                                            break label531;
                                                         case 130160508:
                                                            break label463;
                                                         case 205808520:
                                                            var85 ^= 1576964052;
                                                            break label463;
                                                         case 1076164615:
                                                      }
                                                   }

                                                   if (var1.getItem() instanceof ItemArmor == (501064955 ^ var85)) {
                                                      var85 = m1079(var85, 2115344761);
                                                   } else {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -286447656) {
                                                         break label482;
                                                      }

                                                      var85 ^= 1358763696;
                                                      if (var6.getItem() instanceof ItemArmor != (1293988427 ^ var85)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1761972826) {
                                                            break label533;
                                                         }

                                                         var85 ^= 1325872895;
                                                         ItemArmor var7 = (ItemArmor)var1.getItem();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 289154464) {
                                                            break label531;
                                                         }

                                                         var85 = 381670941 ^ var85;
                                                         ItemArmor var8 = (ItemArmor)var6.getItem();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -1530751672) {
                                                            break label484;
                                                         }

                                                         var85 ^= 815989570;
                                                         int var32 = var7.armorType;
                                                         int var62 = var8.armorType;
                                                         if (var32 == var62) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 567971673) {
                                                               break label484;
                                                            }

                                                            var85 = 31738919 ^ var85;
                                                            float var34 = m1068(var6);
                                                            float var64 = m1068(var1);
                                                            float var65 = var64 - 0.05F;
                                                            float var120;
                                                            if (((var120 = var34 - var65) == 0.0F ? 0 : (var120 < 0.0F ? -1 : 1)) > (635379148 ^ var85)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 788065889) {
                                                                  var85 = 928256665 ^ var85;
                                                                  return (boolean)((byte)(311103316 ^ var85));
                                                               }
                                                               break;
                                                            }

                                                            var85 = 1175920718 ^ var85;
                                                         } else {
                                                            var85 = m1079(var85, 1207135337);
                                                         }
                                                      } else {
                                                         label454:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85)) {
                                                               case 91165777:
                                                                  var85 ^= 786993097;
                                                                  break label454;
                                                               case 1536432577:
                                                               default:
                                                                  break label541;
                                                               case 1629826991:
                                                                  break;
                                                               case 1881081224:
                                                                  break label454;
                                                            }
                                                         }
                                                      }
                                                   }

                                                   if (var1.getItem() instanceof ItemSword != (1674067330 ^ var85)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 507636755) {
                                                         break label530;
                                                      }

                                                      var85 ^= 67981341;
                                                      if (var6.getItem() instanceof ItemSword != (1740991903 ^ var85)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1043033339) {
                                                            break label529;
                                                         }

                                                         var85 ^= 590530290;
                                                         float var44 = C128.getDamageScore(var6);
                                                         float var67 = C128.getDamageScore(var1);
                                                         float var68 = var67 - 0.05F;
                                                         float var121;
                                                         if (((var121 = var44 - var68) == 0.0F ? 0 : (var121 < 0.0F ? -1 : 1)) > (1157081965 ^ var85)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 666721130) {
                                                               var85 = 732337234 ^ var85;
                                                               return (boolean)((byte)(1867595582 ^ var85));
                                                            }
                                                            break label531;
                                                         }

                                                         label418:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85)) {
                                                               case 94345428:
                                                                  var85 ^= 1081952280;
                                                                  break label418;
                                                               case 697458073:
                                                                  break;
                                                               case 1090378255:
                                                               default:
                                                                  break label505;
                                                               case 1410381559:
                                                                  break label418;
                                                            }
                                                         }
                                                      } else {
                                                         label429:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85)) {
                                                               case 151970721:
                                                                  var85 ^= 1666158314;
                                                                  break label429;
                                                               case 253064398:
                                                                  break;
                                                               case 436772753:
                                                                  break label429;
                                                               case 784558777:
                                                               default:
                                                                  break label482;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      label439:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85)) {
                                                            case 22254819:
                                                               var85 ^= 1732435703;
                                                               break label439;
                                                            case 235143048:
                                                               break;
                                                            case 966929699:
                                                               break label439;
                                                            case 1148183263:
                                                            default:
                                                               break label476;
                                                         }
                                                      }
                                                   }

                                                   if (var1.getItem() instanceof ItemTool != (76211061 ^ var85)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 609688488) {
                                                         break label476;
                                                      }

                                                      var85 ^= 276845496;
                                                      if (var6.getItem() instanceof ItemTool != (336244941 ^ var85)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -1605007768) {
                                                            break label530;
                                                         }

                                                         var85 ^= 31221528;
                                                         Class var54 = var1.getItem().getClass();
                                                         Class var71 = var6.getItem().getClass();
                                                         if (var54 == var71) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -1363755352) {
                                                               break label541;
                                                            }

                                                            var85 ^= 1680805203;
                                                            float var56 = m1069(var6);
                                                            float var73 = m1069(var1);
                                                            float var74 = var73 - 0.05F;
                                                            float var122;
                                                            if (((var122 = var56 - var74) == 0.0F ? 0 : (var122 < 0.0F ? -1 : 1)) > (1912199814 ^ var85)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1882270669) {
                                                                  var85 = 2146923179 ^ var85;
                                                                  return (boolean)((byte)(235841580 ^ var85));
                                                               }
                                                               break label481;
                                                            }

                                                            label404:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85)) {
                                                                  case 215246490:
                                                                     var85 ^= 1244651545;
                                                                     break label404;
                                                                  case 522289088:
                                                                     break;
                                                                  case 628844482:
                                                                  default:
                                                                     break label532;
                                                                  case 1915780295:
                                                                     break label404;
                                                               }
                                                            }
                                                         } else {
                                                            var85 ^= 771812682;
                                                         }
                                                      } else {
                                                         var85 ^= 802982482;
                                                      }
                                                   } else {
                                                      label398:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85)) {
                                                            case 71446967:
                                                               var85 ^= 1063049706;
                                                            case 582766177:
                                                               break label398;
                                                            case 1708100133:
                                                               break;
                                                            case 2111465665:
                                                            default:
                                                               break label477;
                                                         }
                                                      }
                                                   }
                                                }

                                                var5 += 1003895454 ^ var85;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -558770951) {
                                                   break label531;
                                                }

                                                label337:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85)) {
                                                      case 66005570:
                                                         var85 ^= 383897682;
                                                         break label337;
                                                      case 1352514306:
                                                         break;
                                                      case 1778349186:
                                                      default:
                                                         break label530;
                                                      case 2074418215:
                                                         break label337;
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85) != 127695834) {
                                                      throw null;
                                                   }

                                                   throw new IllegalAccessException();
                                                } catch (IllegalAccessException var81) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var85)) {
                                                      case 1774147177:
                                                         var85 = 1363934569 ^ var85;
                                                         break;
                                                      case 1976435475:
                                                         var85 = m1079(var85, 314955718);
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -471810781) {
                                                      break;
                                                   }

                                                   var85 = m1079(var85, 1885746148);
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1886732648) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (297401940 ^ var85)) {
                                                int var102 = 1415061425 ^ var85;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -980005933
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1006450243 ^ var85)) {
                                                   var102 = 168706344 ^ var85;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 788065889
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (74401099 ^ var85)) {
                                                      var102 = 1685512678 ^ var85;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -471810781
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1339964001 ^ var85)) {
                                                         var102 = 1704361265 ^ var85;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1568691505) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != (524125110 ^ var85));

                                       int var118 = 1060391533 ^ var85;
                                       throw new IllegalAccessException("double");
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1761972826) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != (924432640 ^ var85));

                                    int var117 = 1639594134 ^ var85;
                                    throw new IOException("double");
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1624318464) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != (2061665567 ^ var85));

                                 int var116 = 167476001 ^ var85;
                                 throw new IOException("double");
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 289154464) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (183530287 ^ var85)) {
                                    int var111 = 1304314089 ^ var85;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -558770951
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (703886186 ^ var85)) {
                                       var111 = 1176074389 ^ var85;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 666721130
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1059423975 ^ var85)) {
                                          var111 = 220852892 ^ var85;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 18438522) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1106278856 ^ var85)) {
                                 int var98 = 1069086689 ^ var85;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1806140760
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (2010786021 ^ var85)) {
                                    var98 = 636941984 ^ var85;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 609688488
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (2124928494 ^ var85)) {
                                       var98 = 2127011260 ^ var85;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -909954863
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (265812499 ^ var85)) {
                                          var98 = 139322700 ^ var85;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1931791283) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != (1660441140 ^ var85));

                        int var119 = 287965229 ^ var85;
                        throw new RuntimeException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1774147177) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1060000435 ^ var85)) {
                           int var108 = 665282381 ^ var85;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1605007768 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1238939482 ^ var85)) {
                              var108 = 1165276565 ^ var85;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 507636755 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (325867409 ^ var85)) {
                                 var108 = 1573308773 ^ var85;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -1363755352) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (882196957 ^ var85)) {
                        int var96 = 1424983460 ^ var85;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 1477656442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (844721264 ^ var85)) {
                           var96 = 439946652 ^ var85;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 797145851) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1927367278 ^ var85)) {
                     int var93 = 1344672531 ^ var85;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 1976435475 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (77049294 ^ var85)) {
                        var93 = 231139346 ^ var85;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1882270669 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1066703125 ^ var85)) {
                           var93 = 1564554722 ^ var85;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -286447656) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != (1372201273 ^ var85));

            int var92 = 384114031 ^ var85;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1043033339) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1301346826 ^ var85)) {
               int var106 = 232363798 ^ var85;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 2097681163 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (441159646 ^ var85)) {
                  var106 = 1113232299 ^ var85;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -1450042960) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1086812356 ^ var85)) {
            int var89 = 683194232 ^ var85;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1530751672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (836237131 ^ var85)) {
               var89 = 1026244915 ^ var85;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 567971673 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1452887562 ^ var85)) {
                  var89 = 1507108210 ^ var85;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   private double m1067(ItemStack var1) {
      int var29 = 586352420;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 395852065) {
         var29 = 913298559;
         if (var1 != null) {
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                  case 158899673:
                     var29 = 1308161106;
                  case 1587950964:
                     if (var1.getItem() instanceof ItemArmor != (1308161106 ^ var29)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1875354258) {
                           int var39 = 348688916 ^ var29;
                           return m1068(var1);
                        }
                     } else {
                        label114: {
                           label83:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                                 case 118625446:
                                    var29 ^= 1276535409;
                                 case 545700381:
                                    if (var1.getItem() instanceof ItemSword == (32413219 ^ var29)) {
                                       var29 ^= 1006400264;
                                       if (var1.getItem() instanceof ItemTool == (974316843 ^ var29)) {
                                          m1079(var29, 212677354);
                                          return 1.0;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -795399847) {
                                          int var33 = 1505856048 ^ var29;
                                          return m1069(var1);
                                       }
                                       break label114;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 259305752) {
                                       int var32 = 2141345746 ^ var29;
                                       return C128.getDamageScore(var1);
                                    }
                                    break label83;
                                 case 854207047:
                                    break;
                                 case 1992557329:
                                 default:
                                    break label83;
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 259305752) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1349275134 ^ var29));

                           int var31 = 1998884608 ^ var29;
                           throw new IOException("double");
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1875354258) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1677926498 ^ var29)) {
                           int var34 = 1345363478 ^ var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -914148814 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (2136168388 ^ var29)) {
                              var34 = 1123942267 ^ var29;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1476359442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (741395376 ^ var29)) {
                                 var34 = 612116174 ^ var29;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 513505499 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (706503290 ^ var29)) {
                                    var34 = 1271338629 ^ var29;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -795399847
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1578668289 ^ var29)) {
                                       var34 = 1755450220 ^ var29;
                                       throw new IllegalAccessException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  case 563993145:
                     break;
                  case 1171261556:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1241596407) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 56559346);

                     throw new IOException("double");
               }
            }
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1283546119) {
            return 0.0;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1283546119) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (804628788 ^ var29)) {
            int var10000 = 406812380 ^ var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 395852065 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1772331628 ^ var29)) {
               var10000 = 1728866701 ^ var29;
               throw new IOException("double");
            }
         }
      }
   }

   private static float m1068(ItemStack var0) {
      int var67;
      label95: {
         var67 = 1087918407;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 113412666) {
            var67 = 1473242309;
            if (!(var0.getItem() instanceof ItemArmor)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1098963414) {
                  return 0.0F;
               }
               break label95;
            }

            var67 = m1079(var67, 1854761682);
            ItemArmor var4 = (ItemArmor)var0.getItem();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -904630087) {
               break label95;
            }

            var67 = 1993768868 ^ var67;
            float var5 = var4.damageReduceAmount;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 2091355546) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 2091355546) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (435740131 ^ var67));

               int var73 = 2029102334 ^ var67;
               throw new RuntimeException("double");
            }

            var67 = 508475367 ^ var67;
            int var26 = Enchantment.protection.effectId;
            float var28 = EnchantmentHelper.getEnchantmentLevel(var26, var0);
            float var29 = var28 * 1.5F;
            float var59 = var5 + var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -1898827102) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -1898827102) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (1875074632 ^ var67));

               int var72 = 1701145800 ^ var67;
               throw new IllegalAccessException("double");
            }

            var67 = 989906096 ^ var67;
            int var31 = Enchantment.thorns.effectId;
            float var33 = EnchantmentHelper.getEnchantmentLevel(var31, var0);
            float var34 = var33 * 0.5F;
            float var60 = var59 + var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1456740131) {
               break label95;
            }

            var67 ^= 670313724;
            int var36 = Enchantment.unbreaking.effectId;
            float var38 = EnchantmentHelper.getEnchantmentLevel(var36, var0);
            float var39 = var38 * 0.25F;
            float var61 = var60 + var39;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1769304258) {
               break label95;
            }

            var67 ^= 1414245496;
            int var41 = Enchantment.projectileProtection.effectId;
            float var43 = EnchantmentHelper.getEnchantmentLevel(var41, var0);
            float var44 = var43 * 0.25F;
            float var62 = var61 + var44;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -886566144) {
               break label95;
            }

            var67 = 495338889 ^ var67;
            int var46 = Enchantment.featherFalling.effectId;
            float var48 = EnchantmentHelper.getEnchantmentLevel(var46, var0);
            float var49 = var48 * 0.25F;
            float var63 = var62 + var49;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 656031560) {
               int var71 = 1727319305 ^ var67;
               return var63;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 113412666) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1228664206 ^ var67)) {
               int var10000 = 1096632545 ^ var67;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 656031560 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (533456191 ^ var67)) {
                  var10000 = 169250947 ^ var67;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -904630087) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (689686109 ^ var67)) {
            int var74 = 1591347265 ^ var67;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1456740131 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (133927976 ^ var67)) {
               var74 = 1054362003 ^ var67;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 280778499 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (778889280 ^ var67)) {
                  var74 = 361300246 ^ var67;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -886566144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1693164605 ^ var67)) {
                     var74 = 1424951681 ^ var67;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1098963414 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1087817727 ^ var67)) {
                        var74 = 70308775 ^ var67;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1769304258 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1848629495 ^ var67)) {
                           var74 = 326098964 ^ var67;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static float m1069(ItemStack var0) {
      int var46;
      label298: {
         label297: {
            label296: {
               label295: {
                  label324: {
                     label306: {
                        var46 = 1073094626;
                        label270:
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -5177583) {
                           var46 = 384233759;
                           if (!(var0.getItem() instanceof ItemTool)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1221097224) {
                                 return 0.0F;
                              }
                              break label298;
                           }

                           var46 = 734155179;
                           ItemTool var4 = (ItemTool)var0.getItem();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1578274137) {
                              break label306;
                           }

                           var46 = 1758996426;
                           float var39;
                           if (var4 instanceof ItemPickaxe) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1187069523) {
                                 break label295;
                              }

                              var46 = 1544324985;
                              Block var3 = Blocks.stone;
                              var39 = var4.getStrVsBlock(var0, var3);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -530302006) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -530302006) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1153208351);

                                 throw new IOException("double");
                              }

                              var46 = 610252;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 4882016) {
                                 break label297;
                              }

                              var46 = m1079(var46, 594923680);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 79779741) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var45) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                    case -1775874496:
                                       var46 = 1957715716 ^ var46;
                                       break;
                                    case 467991393:
                                       var46 = 1158154656 ^ var46;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 866432611) {
                                 break label324;
                              }

                              var46 = 805261746 ^ var46;
                           } else {
                              var46 = m1079(var46, 1836464280);
                              if (var4 instanceof ItemSpade != (95297362 ^ var46)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 762378896) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 762378896) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (99066762 ^ var46));

                                    int var55 = 166430980 ^ var46;
                                    throw new IOException("double");
                                 }

                                 var46 = 1855889123 ^ var46;
                                 Block var36 = Blocks.dirt;
                                 var39 = var4.getStrVsBlock(var0, var36);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1501826443) {
                                    break label296;
                                 }

                                 var46 = 175604100 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 171442603) {
                                    break label297;
                                 }

                                 var46 = m1079(var46, 857522322);

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 261199640) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var43) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                       case -2084869488:
                                          var46 = 1347790945 ^ var46;
                                          break;
                                       case -1830943430:
                                          var46 = m1079(var46, 309921172);
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 18229658) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 18229658) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (616351357 ^ var46));

                                       int var10000 = 1835685770 ^ var46;
                                       throw new RuntimeException("double");
                                    }

                                    var46 = m1079(var46, 162071117);
                                 }
                              } else {
                                 var46 = m1079(var46, 1464778865);
                                 if (var4 instanceof ItemAxe != (1390468899 ^ var46)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1761150694) {
                                       break label296;
                                    }

                                    var46 = 128718755 ^ var46;
                                    Block var37 = Blocks.log;
                                    var39 = var4.getStrVsBlock(var0, var37);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1436138494) {
                                       break label270;
                                    }

                                    var46 = 169502030 ^ var46;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -88773006) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1377173272) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (636798749 ^ var46)) {
                                             int var61 = 855300582 ^ var46;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -88773006
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1576293549 ^ var46)) {
                                                var61 = 2004258652 ^ var46;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }

                                    label285:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                          case 146255849:
                                             var46 ^= 408194179;
                                             break label285;
                                          case 765734412:
                                             break;
                                          case 1369150843:
                                             break label285;
                                          case 1483147625:
                                          default:
                                             break label306;
                                       }
                                    }

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 160720775) {
                                          throw null;
                                       }

                                       throw new IllegalAccessException();
                                    } catch (IllegalAccessException var44) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                          case 245053033:
                                             var46 = m1079(var46, 1199980759);
                                             break;
                                          case 940640874:
                                             var46 = m1079(var46, 559351639);
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 849948883) {
                                       break label297;
                                    }

                                    label278:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                          case 105160583:
                                             var46 ^= 803135844;
                                          case 1014274352:
                                             break label278;
                                          case 1362608902:
                                          default:
                                             break label298;
                                          case 1530643464:
                                       }
                                    }
                                 } else {
                                    var46 = 199838845 ^ var46;
                                    var39 = 1.0F;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -934503694) {
                                       break label324;
                                    }

                                    var46 = 276976672 ^ var46;
                                 }
                              }
                           }

                           int var28 = Enchantment.efficiency.effectId;
                           float var30 = EnchantmentHelper.getEnchantmentLevel(var28, var0);
                           float var31 = var30 * 0.5F;
                           float var38 = var39 + var31;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1281244146) {
                              int var70 = 1137277085 ^ var46;
                              return var38;
                           }
                           break label295;
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1436138494) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (365975992 ^ var46)) {
                              int var63 = 1257568573 ^ var46;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 467991393 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1558874967 ^ var46)) {
                                 var63 = 1080514411 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -5177583 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (754885959 ^ var46)) {
                                    var63 = 1872340203 ^ var46;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1578274137) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1326126496 ^ var46));

                     int var74 = 586935560 ^ var46;
                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 866432611) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1438372812 ^ var46)) {
                        int var71 = 998576781 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1983418089 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1694141201 ^ var46)) {
                           var71 = 1667813075 ^ var46;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -934503694 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (940978274 ^ var46)) {
                              var71 = 2050562090 ^ var46;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1187069523) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (515892405 ^ var46)) {
                     int var68 = 876423452 ^ var46;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1281244146 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (940790141 ^ var46)) {
                        var68 = 1089681072 ^ var46;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1501826443) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1835015565 ^ var46)) {
                  int var66 = 1629653190 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1761150694 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (910025977 ^ var46)) {
                     var66 = 1778685878 ^ var46;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 4882016) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1012246610 ^ var46)) {
               int var56 = 88307000 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 849948883 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1409773658 ^ var46)) {
                  var56 = 506229369 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1830943430 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1653926268 ^ var46)) {
                     var56 = 1032607598 ^ var46;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 171442603 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (650156153 ^ var46)) {
                        var56 = 983658573 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1775874496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (60158265 ^ var46)) {
                           var56 = 126795730 ^ var46;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1221097224) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1144436731 ^ var46));

      int var75 = 1571295823 ^ var46;
      throw new RuntimeException("double");
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      int var42;
      label199: {
         label198: {
            label197: {
               var42 = 713145415;
               label196:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1410196025) {
                  var42 = 1702245492;
                  if (!stealingIndicator.isEnabled()) {
                     m1079(var42, 1674205125);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 733062051) {
                     break label197;
                  }

                  var42 = 1730767014;
                  if (!stealing) {
                     m1079(var42, 1637157655);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 961234227) {
                     break label197;
                  }

                  var42 = 1548038518;
                  Minecraft var3 = mc;
                  ScaledResolution var10 = new ScaledResolution(var3);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -500593742) {
                     break label198;
                  }

                  var42 = 736312111;
                  Object var13;
                  if (C296.customFont.isEnabled()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1595529593) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1595529593) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1499373128);

                        throw new RuntimeException("double");
                     }

                     var42 = 415643216;
                     var13 = tenacityFont20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -969821568) {
                        break label196;
                     }

                     var42 = m1079(var42, 1039197585);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 135929715) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var39) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                           case 154860683:
                              var42 = m1079(var42, 461768210);
                              break;
                           case 699833865:
                              var42 = 1603766850 ^ var42;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -720712677) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -720712677) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (661743797 ^ var42));

                           int var10000 = 455481807 ^ var42;
                           throw new RuntimeException("double");
                        }

                        var42 = m1079(var42, 734962371);
                     }
                  } else {
                     label188:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                           case 77174517:
                              break;
                           case 84437320:
                              var42 = 1626611200;
                           case 1408440200:
                              var13 = mc.fontRendererObj;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 127987715) {
                                 var42 = 832300352 ^ var42;
                                 break label188;
                              }
                           case 1127224521:
                           default:
                              break label199;
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1954555390) {
                     break label197;
                  }

                  var42 = 548783973 ^ var42;
                  String var16 = gqtyqpxjqc(m1076(), var42);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1898847957) {
                     var42 = 748858752 ^ var42;
                     float var19 = var10.getScaledWidth();
                     float var20 = var19 / 2.0F;
                     String var5 = gqtyqpxjqc(m1077(), var42);
                     float var23 = ((C407)var13).getStringWidth(var5);
                     float var24 = var23 / 2.0F;
                     float var21 = var20 - var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -339440342) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -339440342) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1298973241 ^ var42));

                        int var52 = 1000551099 ^ var42;
                        throw new RuntimeException("double");
                     }

                     var42 = 1419909014 ^ var42;
                     float var27 = var10.getScaledHeight();
                     float var28 = var27 / 2.0F;
                     float var29 = var28 + 10.0F;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1322529176) {
                        var42 = 35092399 ^ var42;
                        Color var35 = C296.getClientColors().getFirst();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1584368864) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1584368864) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (340341964 ^ var42));

                           int var51 = 556583559 ^ var42;
                           throw new RuntimeException("double");
                        }

                        var42 = 320758584 ^ var42;
                        ((C407)var13).drawStringWithShadow(var16, var21, var29, var35);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -962816736) {
                           int var50 = 510652693 ^ var42;
                           return;
                        }
                        break label198;
                     }
                     break label197;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1410196025) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1837326315 ^ var42)) {
                     int var47 = 1100831570 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1898847957 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (785189602 ^ var42)) {
                        var47 = 1628188657 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -969821568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (75934926 ^ var42)) {
                           var47 = 350445253 ^ var42;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 961234227) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (230600600 ^ var42)) {
                  int var58 = 588292676 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 733062051 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1556738523 ^ var42)) {
                     var58 = 388369848 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1322529176 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1965331389 ^ var42)) {
                        var58 = 1732909383 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1954555390 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1587385245 ^ var42)) {
                           var58 = 1436080910 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 699833865 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (720729771 ^ var42)) {
                              var58 = 1307195566 ^ var42;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 154860683) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (677936979 ^ var42)) {
               int var55 = 741427339 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -962816736 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (608117565 ^ var42)) {
                  var55 = 1911059385 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -500593742 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1511173907 ^ var42)) {
                     var55 = 440681521 ^ var42;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 904076680) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (2000617234 ^ var42)) {
            int var53 = 2049067281 ^ var42;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 127987715 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (339409593 ^ var42)) {
               var53 = 22682592 ^ var42;
               throw new RuntimeException("double");
            }
         }
      }
   }

   @Override
   public void onEnable() {
      int var10 = 751898564;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1720221217) {
         var10 = 232653933;
         this.f1283.clear();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1861231464) {
            var10 = 256532499;
            boolean var2 = true;
            this.f1285 = var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 2052259992) {
               var10 = 648902636;
               this.f1286 = 0L;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 896253793) {
                  var10 = 1342697356;
                  super.onEnable();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -2143323038) {
                     return;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -2143323038) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 229679856);

                  throw new IOException("double");
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 896253793) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1113163868 ^ var10)) {
                  int var10000 = 482999884 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 2052259992 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (2115413079 ^ var10)) {
                     var10000 = 717634723 ^ var10;
                     throw new RuntimeException();
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1861231464) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 440874037
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 803269731
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2018631008
            );

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1720221217) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 209232381);

         throw new IOException("double");
      }
   }

   @Override
   public void onDisable() {
      int var9 = 4793383;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 38347064) {
         var9 = 412349248;
         boolean var2 = true;
         this.f1285 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -996173312) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -996173312) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 718384562);

            throw new RuntimeException("double");
         }

         var9 = 1814740580;
         this.f1286 = 0L;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1633022755) {
            var9 = 227339993;
            stealing = false;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1818719944) {
               var9 = 1053668273;
               super.onDisable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -160588407) {
                  return;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -160588407) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (2047206005 ^ var9)) {
            int var10000 = 1413062370 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 38347064 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1410720257 ^ var9)) {
               var10000 = 1521011108 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1633022755 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (119532012 ^ var9)) {
                  var10000 = 394150968 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1818719944 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (533232122 ^ var9)) {
                     var10000 = 2116063150 ^ var9;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   private boolean m1070() {
      int var15 = 670402281;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1068250953) {
         label143: {
            var15 = 1044745808;
            int var3 = 9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -231968127) {
               var15 = 727450705;

               while (true) {
                  byte var2 = (byte)(727450748 ^ var15);
                  if (var3 >= var2) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                           case 67265280:
                              var15 ^= 1101410054;
                              return (boolean)((byte)(1794779990 ^ var15));
                           case 842775265:
                              break;
                           case 1311289098:
                              return (boolean)((byte)(1794779990 ^ var15));
                           case 1836533068:
                           default:
                              break label143;
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1524638345) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1524638345) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (903318789 ^ var15));

                     int var28 = 1695983739 ^ var15;
                     throw new IOException("double");
                  }

                  var15 = 1897010036 ^ var15;
                  Container var7 = mc.thePlayer.inventoryContainer;
                  if (var7.getSlot(var3).getStack() == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -764364502) {
                        var15 = 642698423 ^ var15;
                        return (boolean)((byte)(2080430994 ^ var15));
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -536421229) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1074699722 ^ var15)) {
                           int var24 = 1869339121 ^ var15;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1965167288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1554023536 ^ var15)) {
                              var24 = 1328792267 ^ var15;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1473338043 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (326462519 ^ var15)) {
                                 var24 = 1110036478 ^ var15;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -764364502 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1407864966 ^ var15)
                                    )
                                  {
                                    var24 = 363757017 ^ var15;
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  var15 = m1079(var15, 18397860);
                  var3 += 1532407168 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -625644534) {
                     break;
                  }

                  var15 = 156077356 ^ var15;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 253025620) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var16) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                        case -1965167288:
                           var15 = m1079(var15, 1246066007);
                           break;
                        case -1864825494:
                           var15 = 151382099 ^ var15;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -654948366) {
                        break label143;
                     }

                     var15 ^= 1883425967;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1864825494) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (2020415648 ^ var15)) {
                  int var10000 = 103343027 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -625644534 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1769492361 ^ var15)) {
                     var10000 = 355894381 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -231968127 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1059860722 ^ var15)) {
                        var10000 = 1593573271 ^ var15;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -654948366) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (1066606538 ^ var15));

         int var29 = 1894739583 ^ var15;
         throw new IllegalAccessException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1068250953) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1314849759);

         throw new RuntimeException("double");
      }
   }

   public static boolean canSteal() {
      int var25;
      label240: {
         label214: {
            label213: {
               label241: {
                  var25 = 1387480832;
                  C359 var0 = C359.INSTANCE;
                  if (var0.isEnabled(C223.class)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1785055230) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1785055230) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1336399011);

                        throw new RuntimeException("double");
                     }

                     var25 = 468085715;
                     if (!(mc.currentScreen instanceof GuiChest)) {
                        var25 = m1079(var25, 1030113616);
                        return (boolean)((byte)(645931651 ^ var25));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -550281576) {
                        break label241;
                     }

                     var25 = 1016042244;
                     ContainerChest var2 = (ContainerChest)mc.thePlayer.openContainer;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -461596639) {
                        break label241;
                     }

                     var25 = 559712238;
                     IInventory var3 = var2.getLowerChestInventory();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 182730609) {
                        break label213;
                     }

                     label222: {
                        var25 = 738840972;
                        if (titleCheck.isEnabled()) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1615760481) {
                              break label240;
                           }

                           var25 = 765959560;
                           if (!(var3 instanceof ContainerLocalMenu)) {
                              var25 = m1079(var25, 1817563137);
                              break label222;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1832709185) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1832709185) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 202717010);

                              throw new IOException("double");
                           }

                           var25 = 121469472;
                           if (!((ContainerLocalMenu)var3).realChest) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                                    case 113878339:
                                       var25 = 1106398601;
                                    case 863387920:
                                       break label222;
                                    case 1517585163:
                                    default:
                                       break label240;
                                    case 1836863066:
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 971755776) {
                              break label213;
                           }

                           var25 = 1361370985;
                        } else {
                           var25 = 1361370985;
                        }

                        byte var41 = (byte)(1361370984 ^ var25);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1993934006) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1993934006) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (203672413 ^ var25));

                           int var33 = 1769318021 ^ var25;
                           throw new IllegalAccessException("double");
                        }

                        label181:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                              case 221716991:
                                 var25 ^= 1136342562;
                              case 654788995:
                                 break label181;
                              case 1573262509:
                              default:
                                 break label214;
                              case 1986792075:
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 68535966) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var26) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                              case -1795208616:
                                 var25 ^= 1910789459;
                                 break;
                              case -1556310024:
                                 var25 ^= 1998335719;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 467525827) {
                           break label214;
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                              case 12574485:
                                 int var31 = 782232556 ^ var25;
                                 return (boolean)var41;
                              case 654386065:
                              default:
                                 break label213;
                              case 899438954:
                                 break;
                              case 1625327079:
                                 return (boolean)var41;
                           }
                        }
                     }

                     byte var22 = (byte)(1106398601 ^ var25);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 261254218) {
                        int var29 = 202775165 ^ var25;
                        return (boolean)var22;
                     }
                  } else {
                     label190:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                           case 3869475:
                              var25 = 645931651;
                              return (boolean)((byte)(645931651 ^ var25));
                           case 906936446:
                              break;
                           case 1578407794:
                           default:
                              break label190;
                           case 1914754345:
                              return (boolean)((byte)(645931651 ^ var25));
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 261254218) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (589146289 ^ var25));

                  int var10000 = 1935752692 ^ var25;
                  throw new RuntimeException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1795208616) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (2026686854 ^ var25)) {
                     int var36 = 767343434 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1556310024 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1197205429 ^ var25)) {
                        var36 = 2130377586 ^ var25;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 872485913 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1284948667 ^ var25)) {
                           var36 = 685364047 ^ var25;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -550281576 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (480998167 ^ var25)) {
                              var36 = 739929125 ^ var25;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -461596639 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1266436579 ^ var25)) {
                                 var36 = 319706125 ^ var25;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 971755776) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (734000009 ^ var25)) {
                  int var34 = 1846839144 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 182730609 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1403804786 ^ var25)) {
                     var34 = 170484847 ^ var25;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 467525827) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (1426382249 ^ var25));

         int var32 = 2016534642 ^ var25;
         throw new RuntimeException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1615760481) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (116589567 ^ var25));

      int var30 = 822262625 ^ var25;
      throw new RuntimeException("double");
   }

   @Override
   public void onWorldEvent(C102 var1) {
      int var8 = 1299446045;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1805633770) {
         var8 = 935146230;
         if (!(var1 instanceof C102.Load)) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1108764751) {
            var8 = 553854316;
            this.f1283.clear();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 135867233) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1108764751) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1641693383 ^ var8)) {
            int var10000 = 1487451050 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1805633770 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (572817064 ^ var8)) {
               var10000 = 376235487 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 135867233 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1639216480 ^ var8)) {
                  var10000 = 1056779928 ^ var8;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   static {
      int var18;
      label46: {
         f1290 = new String[15];
         f1290[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
         f1290[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
         f1290[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
         f1290[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
         f1290[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
         f1290[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
         f1290[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
         f1290[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
         f1290[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
         f1290[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
         f1290[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
         f1290[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
         f1290[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
         f1290[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
         f1290[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
         var18 = 1086644364;
         f1289 = ByteBuffer.wrap(m1078()).asCharBuffer().toString();
         int var14 = new Random(5693318647808662924L).nextInt();
         f1287 = 1473412207 ^ var14;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 103220322) {
            var18 = 787398;
            String var1 = gqtyqpxjqc(m1072(), var18);
            boolean var2 = false;
            C295 var0 = new C295(var1, var2);
            silent = var0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 6299184) {
               break label46;
            }

            var18 = 1635742530;
            String var6 = gqtyqpxjqc(m1074(), var18);
            boolean var9 = false;
            C295 var3 = new C295(var6, var9);
            stealingIndicator = var3;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 201038355) {
               break label46;
            }

            var18 = 367709711;
            String var7 = gqtyqpxjqc(m1073(), var18);
            boolean var10 = true;
            C295 var4 = new C295(var7, var10);
            titleCheck = var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1353289608) {
               var18 = 240857707;
               String var8 = gqtyqpxjqc(m1071(), var18);
               boolean var11 = true;
               C295 var5 = new C295(var8, var11);
               freeLook = var5;
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1353289608) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (899828126 ^ var18)) {
               int var10000 = 1624018529 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1926861656 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1315119418 ^ var18)) {
                  var10000 = 730727650 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 103220322 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (431470275 ^ var18)) {
                     var10000 = 637320422 ^ var18;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 201038355) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (728140445 ^ var18)) {
            int var22 = 931234300 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 6299184 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (918693112 ^ var18)) {
               var22 = 1198631267 ^ var18;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public static String gqtyqpxjqc(byte[] var0, int var1) {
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
      String var29 = f1289;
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

   private static byte[] m1071() {
      return new byte[]{0, 0, 0, 9, 0, 0, 0, 0};
   }

   private static byte[] m1072() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 9};
   }

   private static byte[] m1073() {
      return new byte[]{0, 0, 0, 11, 0, 0, 0, 15};
   }

   private static byte[] m1074() {
      return new byte[]{0, 0, 0, 18, 0, 0, 0, 26};
   }

   private static byte[] m1075() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 44};
   }

   private static byte[] m1076() {
      return new byte[]{0, 0, 0, 13, 0, 0, 0, 49};
   }

   private static byte[] m1077() {
      return new byte[]{0, 0, 0, 13, 0, 0, 0, 62};
   }

   private static byte[] m1078() {
      return new byte[]{
         50,
         114,
         48,
         74,
         53,
         82,
         55,
         85,
         55,
         18,
         52,
         124,
         56,
         90,
         55,
         88,
         48,
         92,
         55,
         107,
         55,
         90,
         57,
         84,
         55,
         93,
         55,
         93,
         57,
         76,
         51,
         98,
         55,
         94,
         48,
         77,
         55,
         93,
         49,
         86,
         54,
         23,
         55,
         115,
         57,
         95,
         49,
         84,
         51,
         85,
         55,
         92,
         49,
         101,
         51,
         65,
         55,
         81,
         50,
         84,
         51,
         92,
         49,
         95,
         51,
         91,
         55,
         83,
         50,
         21,
         51,
         121,
         49,
         88,
         51,
         81,
         55,
         93,
         50,
         86,
         51,
         81,
         49,
         66,
         51,
         90,
         55,
         70,
         51,
         96,
         53,
         85,
         53,
         84,
         55,
         70,
         51,
         71,
         49,
         -98,
         49,
         92,
         49,
         97,
         55,
         66,
         53,
         86,
         49,
         88,
         49,
         92,
         49,
         91,
         55,
         88,
         53,
         84,
         49,
         23,
         49,
         30,
         49,
         28,
         49,
         -110,
         54,
         84,
         49,
         107,
         50,
         66,
         57,
         86,
         49,
         84,
         54,
         84,
         49,
         81,
         50,
         88,
         57,
         84,
         49,
         27,
         54,
         22,
         49,
         22
      };
   }

   private static int m1079(int var0, int var1) {
      return var1 ^ var0;
   }
}
