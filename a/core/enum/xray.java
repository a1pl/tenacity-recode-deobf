package a.core.enum;

import java.awt.Color;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import net.minecraft.block.Block;
import net.minecraft.block.BlockOre;
import net.minecraft.block.BlockRedstoneOre;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class C124 extends C72 {
   public static final C60 opacity = new C60("Opacity", 60.0, 100.0, 0.0, 1.0);
   public static final C295 bypass = new C295("Anti-xray bypass", false);
   public static final HashSet<BlockPos> checkedOres = new HashSet<>();
   public static final HashSet<BlockPos> queuedOres = new HashSet<>();
   public static final HashSet<BlockPos> oresToRender = new HashSet<>();
   public static boolean enabled;
   private static C295 f698;
   private static C295 f699;
   private static C295 f700;
   private static C295 f701;
   private static C295 f702;
   private static C295 f703;
   private static C295 f704;
   private final C214 f705;
   private final HashSet<Block> f706;
   private final C311 f707;
   private final C311 f708;
   private World f709;

   public C124() {
      super("XRay", C16.RENDER, "Shows blocks through the world");
      this.f705 = new C214(
         "Ores",
         f698 = new C295("Redstone", true),
         f699 = new C295("Diamond", true),
         f700 = new C295("Emerald", true),
         f701 = new C295("Lapis", true),
         f702 = new C295("Iron", true),
         f703 = new C295("Coal", true),
         f704 = new C295("Gold", true)
      );
      this.f706 = new HashSet<>(
         Arrays.asList(
            Blocks.obsidian,
            Blocks.clay,
            Blocks.mossy_cobblestone,
            Blocks.diamond_ore,
            Blocks.redstone_ore,
            Blocks.iron_ore,
            Blocks.coal_ore,
            Blocks.gold_ore,
            Blocks.emerald_ore,
            Blocks.lapis_ore
         )
      );
      this.f707 = new C311();
      this.f708 = new C311();
      this.addSettings(this.f705, opacity, bypass);
   }

   @Override
   public void onPlayerMoveUpdateEvent(C303 var1) {
      if (bypass.isEnabled() && !mc.isSingleplayer()) {
         if (this.f707.hasTimeElapsed(2000L)) {
            this.search();
            this.f707.reset();
         }

         if (!queuedOres.isEmpty()) {
            C92.runAsync(() -> {
               for (int var0 = 0; var0 < 18; var0++) {
                  if (queuedOres.size() < 1 || queuedOres.size() < var0 + 1) {
                     return;
                  }

                  BlockPos var1x = queuedOres.iterator().next();
                  queuedOres.remove(var1x);
                  C73.sendPacketNoEvent(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK, var1x, EnumFacing.DOWN));
                  checkedOres.add(var1x);
                  C92.schedule(() -> checkedOres.remove(var1x), 30L, TimeUnit.SECONDS);
               }
            });
         }
      }
   }

   public static boolean isWhitelisted(Block var0) {
      for (C124.Ore var4 : C124.Ore.values()) {
         if (var4.f2428 == var0) {
            return var4.f2430.isEnabled();
         }
      }

      return false;
   }

   public static boolean isExposed(
      IBlockAccess var0, BlockPos var1, EnumFacing var2, double var3, double var5, double var7, double var9, double var11, double var13
   ) {
      return var2 == EnumFacing.DOWN && var3 > 0.0
         || var2 == EnumFacing.UP && var5 < 1.0
         || var2 == EnumFacing.NORTH && var7 > 0.0
         || var2 == EnumFacing.SOUTH && var9 < 1.0
         || var2 == EnumFacing.WEST && var11 > 0.0
         || var2 == EnumFacing.EAST && var13 < 1.0
         || !var0.getBlockState(var1).getBlock().isOpaqueCube();
   }

   @Override
   public void onEnable() {
      enabled = true;
      mc.renderGlobal.loadRenderers();
      super.onEnable();
   }

   @Override
   public void onDisable() {
      enabled = false;
      super.onDisable();
      mc.renderGlobal.loadRenderers();
   }

   public void search() {
      if (mc.theWorld != null && this.f709 != mc.theWorld) {
         this.f709 = mc.theWorld;
         oresToRender.clear();
         checkedOres.clear();
         queuedOres.clear();
      }

      C92.runAsync(
         () -> {
            for (int var2 = -var1; var2 <= var1; var2++) {
               for (int var3 = -var1; var3 <= var1; var3++) {
                  for (int var4 = -var1; var4 <= var1; var4++) {
                     BlockPos var5 = new BlockPos(mc.thePlayer.posX + var2, mc.thePlayer.posY + var3, mc.thePlayer.posZ + var4);
                     Block var6 = mc.theWorld.getBlockState(var5).getBlock();
                     if ((var6 instanceof BlockOre || var6 instanceof BlockRedstoneOre)
                        && !checkedOres.contains(var5)
                        && !queuedOres.contains(var5)
                        && this.f706.contains(var6)
                        && this.shouldAdd(var6, var5)) {
                        queuedOres.add(var5);
                     }
                  }
               }
            }
         }
      );
   }

   public boolean shouldAdd(Block var1, BlockPos var2) {
      for (EnumFacing var6 : EnumFacing.VALUES) {
         if (isExposed(
            mc.theWorld,
            var2.offset(var6),
            var6,
            var1.getBlockBoundsMinY(),
            var1.getBlockBoundsMaxY(),
            var1.getBlockBoundsMinZ(),
            var1.getBlockBoundsMaxZ(),
            var1.getBlockBoundsMinX(),
            var1.getBlockBoundsMaxX()
         )) {
            return false;
         }
      }

      return true;
   }

   private static enum Ore {
      DIAMOND(Blocks.diamond_ore, new Color(93, 235, 245), C124.f699),
      IRON(Blocks.iron_ore, Color.WHITE, C124.f702),
      GOLD(Blocks.gold_ore, new Color(239, 236, 79), C124.f704),
      REDSTONE(Blocks.redstone_ore, Color.RED, C124.f698),
      REDSTONE_LIT(Blocks.lit_redstone_ore, Color.RED, C124.f698),
      COAL(Blocks.coal_ore, Color.BLACK, C124.f703),
      LAPIS(Blocks.lapis_ore, new Color(21, 69, 185), C124.f701),
      EMERALD(Blocks.emerald_ore, new Color(23, 221, 98), C124.f700);

      private final Block f2428;
      private final Color f2429;
      private final C295 f2430;

      private Ore(Block var3, Color var4, C295 var5) {
         this.f2428 = var3;
         this.f2429 = var4;
         this.f2430 = var5;
      }
   }
}
