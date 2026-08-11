package net.minecraft.command;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class CommandSpreadPlayers extends CommandBase {
    @Override
    public String getCommandName() {
        return "spreadplayers";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.spreadplayers.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 6) {
            throw new WrongUsageException("commands.spreadplayers.usage");
        }

        int var3 = 0;
        BlockPos var4 = par0.getPosition();
        double var5 = parseDouble(var4.getX(), par1[var3++], true);
        double var7 = parseDouble(var4.getZ(), par1[var3++], true);
        double var9 = parseDouble(par1[var3++], 0.0);
        double var11 = parseDouble(par1[var3++], var9 + 1.0);
        boolean var13 = parseBoolean(par1[var3++]);
        ArrayList var14 = Lists.newArrayList();

        while (var3 < par1.length) {
            String var15 = par1[var3++];
            if (PlayerSelector.hasArguments(var15)) {
                List var16 = PlayerSelector.matchEntities(par0, var15, Entity.class);
                if (var16.size() == 0) {
                    throw new EntityNotFoundException();
                }

                var14.addAll(var16);
            } else {
                EntityPlayerMP var22 = MinecraftServer.getServer().getConfigurationManager().getPlayerByUsername(var15);
                if (var22 == null) {
                    throw new PlayerNotFoundException();
                }

                var14.add(var22);
            }
        }

        par0.setCommandStat(CommandResultStats.Type.AFFECTED_ENTITIES, var14.size());
        if (var14.isEmpty()) {
            throw new EntityNotFoundException();
        }

        par0.addChatMessage(
            new ChatComponentTranslation(
                "commands.spreadplayers.spreading." + (var13 ? "teams" : "players"),
                var14.size(),
                var11,
                var5,
                var7,
                var9
            )
        );
        this.func_110669_a(
            par0,
            var14,
            new CommandSpreadPlayers.Position(var5, var7),
            var9,
            var11,
            ((Entity)var14.get(0)).worldObj,
            var13
        );
    }

    private void func_110669_a(
        ICommandSender par0,
        List<Entity> par1,
        CommandSpreadPlayers.Position par2,
        double par3,
        double par4,
        World par5,
        boolean par6
    ) throws CommandException {
        Random var10 = new Random();
        double var11 = par2.field_111101_a - par5;
        double var13 = par2.field_111100_b - par5;
        double var15 = par2.field_111101_a + par5;
        double var17 = par2.field_111100_b + par5;
        CommandSpreadPlayers.Position[] var19 = this.func_110670_a(
            var10, par6 ? this.func_110667_a(par1) : par1.size(), var11, var13, var15, var17
        );
        int var20 = this.func_110668_a(par2, par3, par5, var10, var11, var13, var15, var17, var19, par6);
        double var21 = this.func_110671_a(par1, par5, var19, par6);
        notifyOperators(
            par0,
            this,
            "commands.spreadplayers.success." + (par6 ? "teams" : "players"),
            var19.length,
            par2.field_111101_a,
            par2.field_111100_b
        );
        if (var19.length > 1) {
            par0.addChatMessage(
                new ChatComponentTranslation(
                    "commands.spreadplayers.info." + (par6 ? "teams" : "players"), String.format("%.2f", var21), var20
                )
            );
        }
    }

    private int func_110667_a(List<Entity> par0) {
        HashSet var2 = Sets.newHashSet();

        for (Entity var4 : par0) {
            if (var4 instanceof EntityPlayer) {
                var2.add(((EntityPlayer)var4).getTeam());
            } else {
                var2.add((Team)null);
            }
        }

        return var2.size();
    }

    private int func_110668_a(
        CommandSpreadPlayers.Position par0,
        double par1,
        World par2,
        Random par3,
        double par4,
        double par5,
        double par6,
        double par7,
        CommandSpreadPlayers.Position[] par8,
        boolean par9
    ) throws CommandException {
        boolean var16 = true;
        double var17 = Float.MAX_VALUE;

        int var19;
        for (var19 = 0; var19 < 10000 && var16; var19++) {
            var16 = false;
            var17 = Float.MAX_VALUE;

            for (int var20 = 0; var20 < par8.length; var20++) {
                CommandSpreadPlayers.Position var21 = par8[var20];
                int var22 = 0;
                CommandSpreadPlayers.Position var23 = new CommandSpreadPlayers.Position();

                for (int var24 = 0; var24 < par8.length; var24++) {
                    if (var20 != var24) {
                        CommandSpreadPlayers.Position var25 = par8[var24];
                        double var26 = var21.func_111099_a(var25);
                        var17 = Math.min(var26, var17);
                        if (var26 < par1) {
                            var22++;
                            var23.field_111101_a = var23.field_111101_a + (var25.field_111101_a - var21.field_111101_a);
                            var23.field_111100_b = var23.field_111100_b + (var25.field_111100_b - var21.field_111100_b);
                        }
                    }
                }

                if (var22 > 0) {
                    var23.field_111101_a /= var22;
                    var23.field_111100_b /= var22;
                    double var32 = var23.func_111096_b();
                    if (var32 > 0.0) {
                        var23.func_111095_a();
                        var21.func_111094_b(var23);
                    } else {
                        var21.func_111097_a(par4, par5, par7, (double)par9, par7);
                    }

                    var16 = true;
                }

                if (var21.func_111093_a(par5, par7, (double)par9, par7)) {
                    var16 = true;
                }
            }

            if (!var16) {
                for (CommandSpreadPlayers.Position var31 : par8) {
                    if (!var31.func_111098_b(par3)) {
                        var31.func_111097_a(par4, par5, par7, (double)par9, par7);
                        var16 = true;
                    }
                }
            }
        }

        if (var19 >= 10000) {
            throw new CommandException(
                "commands.spreadplayers.failure." + (par9 ? "teams" : "players"),
                par8.length,
                par0.field_111101_a,
                par0.field_111100_b,
                String.format("%.2f", var17)
            );
        } else {
            return var19;
        }
    }

    private double func_110671_a(List<Entity> par0, World par1, CommandSpreadPlayers.Position[] par2, boolean par3) {
        double var5 = 0.0;
        int var7 = 0;
        HashMap var8 = Maps.newHashMap();

        for (int var9 = 0; var9 < par0.size(); var9++) {
            Entity var10 = (Entity)par0.get(var9);
            CommandSpreadPlayers.Position var11;
            if (par3) {
                Team var12 = var10 instanceof EntityPlayer ? ((EntityPlayer)var10).getTeam() : null;
                if (!var8.containsKey(var12)) {
                    var8.put(var12, par2[var7++]);
                }

                var11 = (CommandSpreadPlayers.Position)var8.get(var12);
            } else {
                var11 = par2[var7++];
            }

            var10.setPositionAndUpdate(
                MathHelper.floor_double(var11.field_111101_a) + 0.5F,
                var11.func_111092_a(par1),
                MathHelper.floor_double(var11.field_111100_b) + 0.5
            );
            double var17 = Double.MAX_VALUE;

            for (int var14 = 0; var14 < par2.length; var14++) {
                if (var11 != par2[var14]) {
                    double var15 = var11.func_111099_a(par2[var14]);
                    var17 = Math.min(var15, var17);
                }
            }

            var5 += var17;
        }

        return var5 / par0.size();
    }

    private CommandSpreadPlayers.Position[] func_110670_a(
        Random par0, int par1, double par2, double par3, double par4, double par5
    ) {
        CommandSpreadPlayers.Position[] var11 = new CommandSpreadPlayers.Position[par1];

        for (int var12 = 0; var12 < var11.length; var12++) {
            CommandSpreadPlayers.Position var13 = new CommandSpreadPlayers.Position();
            var13.func_111097_a(par0, par2, par4, par4, par5);
            var11[var12] = var13;
        }

        return var11;
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length >= 1 && par1.length <= 2 ? func_181043_b(par1, 0, par2) : null;
    }

    static class Position {
        double field_111101_a;
        double field_111100_b;

        Position() {
        }

        Position(double par0, double par1) {
            this.field_111101_a = par0;
            this.field_111100_b = par1;
        }

        double func_111099_a(CommandSpreadPlayers.Position par0) {
            double var2 = this.field_111101_a - par0.field_111101_a;
            double var4 = this.field_111100_b - par0.field_111100_b;
            return Math.sqrt(var2 * var2 + var4 * var4);
        }

        void func_111095_a() {
            double var1 = this.func_111096_b();
            this.field_111101_a /= var1;
            this.field_111100_b /= var1;
        }

        float func_111096_b() {
            return MathHelper.sqrt_double(
                this.field_111101_a * this.field_111101_a + this.field_111100_b * this.field_111100_b
            );
        }

        public void func_111094_b(CommandSpreadPlayers.Position par0) {
            this.field_111101_a = this.field_111101_a - par0.field_111101_a;
            this.field_111100_b = this.field_111100_b - par0.field_111100_b;
        }

        public boolean func_111093_a(double par0, double par1, double par2, double par3) {
            boolean var9 = false;
            if (this.field_111101_a < par0) {
                this.field_111101_a = par0;
                var9 = true;
            } else if (this.field_111101_a > par2) {
                this.field_111101_a = par2;
                var9 = true;
            }

            if (this.field_111100_b < par2) {
                this.field_111100_b = par2;
                var9 = true;
            } else if (this.field_111100_b > par3) {
                this.field_111100_b = par3;
                var9 = true;
            }

            return var9;
        }

        public int func_111092_a(World par0) {
            BlockPos var2 = new BlockPos(this.field_111101_a, 256.0, this.field_111100_b);

            while (var2.getY() > 0) {
                var2 = var2.down();
                if (par0.getBlockState(var2).getBlock().getMaterial() != Material.air) {
                    return var2.getY() + 1;
                }
            }

            return 257;
        }

        public boolean func_111098_b(World par0) {
            BlockPos var2 = new BlockPos(this.field_111101_a, 256.0, this.field_111100_b);

            while (var2.getY() > 0) {
                var2 = var2.down();
                Material var3 = par0.getBlockState(var2).getBlock().getMaterial();
                if (var3 != Material.air) {
                    return !var3.isLiquid() && var3 != Material.fire;
                }
            }

            return false;
        }

        public void func_111097_a(Random par0, double par1, double par2, double par3, double par4) {
            this.field_111101_a = MathHelper.getRandomDoubleInRange(par0, par1, par3);
            this.field_111100_b = MathHelper.getRandomDoubleInRange(par0, par3, par4);
        }
    }
}
