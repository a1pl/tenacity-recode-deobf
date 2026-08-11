package dev.tenacity.module.impl.render;


import dev.tenacity.utils.client.addons.rise.PlayerRotation;
import dev.tenacity.module.Category;
import dev.tenacity.utils.misc.Multithreading;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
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

public class XRay extends Module {
    public static final NumberSetting opacity = new NumberSetting("Opacity", 60.0, 100.0, 0.0, 1.0);
    public static final BooleanSetting bypass = new BooleanSetting("Anti-xray bypass", false);
    public static final HashSet<BlockPos> checkedOres = new HashSet<>();
    public static final HashSet<BlockPos> queuedOres = new HashSet<>();
    public static final HashSet<BlockPos> oresToRender = new HashSet<>();
    public static boolean enabled;
    private static BooleanSetting f725;
    private static BooleanSetting f726;
    private static BooleanSetting f727;
    private static BooleanSetting f728;
    private static BooleanSetting f729;
    private static BooleanSetting f730;
    private static BooleanSetting f731;
    private final MultipleBoolSetting f732;
    private final HashSet<Block> f733;
    private final TimerUtil f734;
    private final TimerUtil f735;
    private World f736;

    public XRay() {
        super("XRay", Category.RENDER, "Shows blocks through the world");
        this.f732 = new MultipleBoolSetting(
            "Ores",
            f725 = new BooleanSetting("Redstone", true),
            f726 = new BooleanSetting("Diamond", true),
            f727 = new BooleanSetting("Emerald", true),
            f728 = new BooleanSetting("Lapis", true),
            f729 = new BooleanSetting("Iron", true),
            f730 = new BooleanSetting("Coal", true),
            f731 = new BooleanSetting("Gold", true)
        );
        this.f733 = new HashSet<>(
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
        this.f734 = new TimerUtil();
        this.f735 = new TimerUtil();
        this.addSettings(this.f732, opacity, bypass);
    }

    @Override
    public void onPlayerMoveUpdateEvent(PlayerRotation par0) {
        if (bypass.isEnabled() && !mc.isSingleplayer()) {
            if (this.f734.hasTimeElapsed(2000L)) {
                this.search();
                this.f734.reset();
            }

            if (!queuedOres.isEmpty()) {
                Multithreading.runAsync(
                    () -> {
                        for (int var0 = 0; var0 < 18; var0++) {
                            if (queuedOres.size() < 1 || queuedOres.size() < var0 + 1) {
                                return;
                            }

                            BlockPos var1 = queuedOres.iterator().next();
                            queuedOres.remove(var1);
                            PacketUtils.sendPacketNoEvent(
                                new C07PacketPlayerDigging(
                                    C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK, var1, EnumFacing.DOWN
                                )
                            );
                            checkedOres.add(var1);
                            Multithreading.schedule(() -> checkedOres.remove(var1), 30L, TimeUnit.SECONDS);
                        }
                    }
                );
            }
        }
    }

    public static boolean isWhitelisted(Block par0) {
        for (XRay.Ore var4 : XRay.Ore.values()) {
            if (var4.f2486 == par0) {
                return var4.f2488.isEnabled();
            }
        }

        return false;
    }

    public static boolean isExposed(
        IBlockAccess par0,
        BlockPos par1,
        EnumFacing par2,
        double par3,
        double par4,
        double par5,
        double par6,
        double par7,
        double par8
    ) {
        return par2 == EnumFacing.DOWN && par3 > 0.0
            || par2 == EnumFacing.UP && par5 < 1.0
            || par2 == EnumFacing.NORTH && par7 > 0.0
            || par2 == EnumFacing.SOUTH && par6 < 1.0
            || par2 == EnumFacing.WEST && par7 > 0.0
            || par2 == EnumFacing.EAST && par8 < 1.0
            || !par0.getBlockState(par1).getBlock().isOpaqueCube();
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
        if (mc.theWorld != null && this.f736 != mc.theWorld) {
            this.f736 = mc.theWorld;
            oresToRender.clear();
            checkedOres.clear();
            queuedOres.clear();
        }

        byte var1 = 3;
        Multithreading.runAsync(
            () -> {
                for (int var2 = -var1; var2 <= var1; var2++) {
                    for (int var3 = -var1; var3 <= var1; var3++) {
                        for (int var4 = -var1; var4 <= var1; var4++) {
                            BlockPos var5 = new BlockPos(
                                mc.thePlayer.posX + var2, mc.thePlayer.posY + var3, mc.thePlayer.posZ + var4
                            );
                            Block var6 = mc.theWorld.getBlockState(var5).getBlock();
                            if ((var6 instanceof BlockOre || var6 instanceof BlockRedstoneOre)
                                && !checkedOres.contains(var5)
                                && !queuedOres.contains(var5)
                                && this.f733.contains(var6)
                                && this.shouldAdd(var6, var5)) {
                                queuedOres.add(var5);
                            }
                        }
                    }
                }
            }
        );
    }

    public boolean shouldAdd(Block par0, BlockPos par1) {
        for (EnumFacing var6 : EnumFacing.VALUES) {
            if (isExposed(
                mc.theWorld,
                par1.offset(var6),
                var6,
                par0.getBlockBoundsMinY(),
                par0.getBlockBoundsMaxY(),
                par0.getBlockBoundsMinZ(),
                par0.getBlockBoundsMaxZ(),
                par0.getBlockBoundsMinX(),
                par0.getBlockBoundsMaxX()
            )) {
                return false;
            }
        }

        return true;
    }

    private enum Ore {
        DIAMOND(Blocks.diamond_ore, new Color(93, 235, 245), XRay.f726),
        IRON(Blocks.iron_ore, Color.WHITE, XRay.f729),
        GOLD(Blocks.gold_ore, new Color(239, 236, 79), XRay.f731),
        REDSTONE(Blocks.redstone_ore, Color.RED, XRay.f725),
        REDSTONE_LIT(Blocks.lit_redstone_ore, Color.RED, XRay.f725),
        COAL(Blocks.coal_ore, Color.BLACK, XRay.f730),
        LAPIS(Blocks.lapis_ore, new Color(21, 69, 185), XRay.f728),
        EMERALD(Blocks.emerald_ore, new Color(23, 221, 98), XRay.f727);

        private final Block f2486;
        private final Color f2487;
        private final BooleanSetting f2488;

        Ore(Block par2, Color par3, BooleanSetting par4) {
            this.f2486 = par2;
            this.f2487 = par3;
            this.f2488 = par4;
        }
    }
}
