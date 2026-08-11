package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class CommandStats extends CommandBase {
    @Override
    public String getCommandName() {
        return "stats";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.stats.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 1) {
            throw new WrongUsageException("commands.stats.usage");
        }

        boolean var3;
        if (par1[0].equals("entity")) {
            var3 = false;
        } else {
            if (!par1[0].equals("block")) {
                throw new WrongUsageException("commands.stats.usage");
            }

            var3 = true;
        }

        int var4;
        if (var3) {
            if (par1.length < 5) {
                throw new WrongUsageException("commands.stats.block.usage");
            }

            var4 = 4;
        } else {
            if (par1.length < 3) {
                throw new WrongUsageException("commands.stats.entity.usage");
            }

            var4 = 2;
        }

        String var5 = par1[var4++];
        if ("set".equals(var5)) {
            if (par1.length < var4 + 3) {
                if (var4 == 5) {
                    throw new WrongUsageException("commands.stats.block.set.usage");
                }

                throw new WrongUsageException("commands.stats.entity.set.usage");
            }
        } else {
            if (!"clear".equals(var5)) {
                throw new WrongUsageException("commands.stats.usage");
            }

            if (par1.length < var4 + 1) {
                if (var4 == 5) {
                    throw new WrongUsageException("commands.stats.block.clear.usage");
                }

                throw new WrongUsageException("commands.stats.entity.clear.usage");
            }
        }

        CommandResultStats.Type var6 = CommandResultStats.Type.getTypeByName(par1[var4++]);
        if (var6 == null) {
            throw new CommandException("commands.stats.failed");
        }

        World var7 = par0.getEntityWorld();
        CommandResultStats var8;
        if (var3) {
            BlockPos var9 = parseBlockPos(par0, par1, 1, false);
            TileEntity var10 = var7.getTileEntity(var9);
            if (var10 == null) {
                throw new CommandException("commands.stats.noCompatibleBlock", var9.getX(), var9.getY(), var9.getZ());
            }

            if (var10 instanceof TileEntityCommandBlock) {
                var8 = ((TileEntityCommandBlock)var10).getCommandResultStats();
            } else {
                if (!(var10 instanceof TileEntitySign)) {
                    throw new CommandException(
                        "commands.stats.noCompatibleBlock", var9.getX(), var9.getY(), var9.getZ()
                    );
                }

                var8 = ((TileEntitySign)var10).getStats();
            }
        } else {
            Entity var14 = getEntity(par0, par1[1]);
            var8 = var14.getCommandStats();
        }

        if ("set".equals(var5)) {
            String var15 = par1[var4++];
            String var17 = par1[var4];
            if (var15.length() == 0 || var17.length() == 0) {
                throw new CommandException("commands.stats.failed");
            }

            CommandResultStats.setScoreBoardStat(var8, var6, var15, var17);
            notifyOperators(par0, this, "commands.stats.success", var6.getTypeName(), var17, var15);
        } else if ("clear".equals(var5)) {
            CommandResultStats.setScoreBoardStat(var8, var6, (String)null, (String)null);
            notifyOperators(par0, this, "commands.stats.cleared", var6.getTypeName());
        }

        if (var3) {
            BlockPos var16 = parseBlockPos(par0, par1, 1, false);
            TileEntity var18 = var7.getTileEntity(var16);
            var18.markDirty();
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, "entity", "block")
            : (
                par1.length == 2 && par1[0].equals("entity")
                    ? getListOfStringsMatchingLastWord(par1, this.func_175776_d())
                    : (
                        par1.length >= 2 && par1.length <= 4 && par1[0].equals("block")
                            ? func_175771_a(par1, 1, par2)
                            : (
                                (par1.length != 3 || !par1[0].equals("entity"))
                                        && (par1.length != 5 || !par1[0].equals("block"))
                                    ? (
                                        (par1.length != 4 || !par1[0].equals("entity"))
                                                && (par1.length != 6 || !par1[0].equals("block"))
                                            ? (
                                                par1.length == 6 && par1[0].equals("entity")
                                                        || par1.length == 8 && par1[0].equals("block")
                                                    ? getListOfStringsMatchingLastWord(par1, this.func_175777_e())
                                                    : null
                                            )
                                            : getListOfStringsMatchingLastWord(
                                                par1, CommandResultStats.Type.getTypeNames()
                                            )
                                    )
                                    : getListOfStringsMatchingLastWord(par1, "set", "clear")
                            )
                    )
            );
    }

    protected String[] func_175776_d() {
        return MinecraftServer.getServer().getAllUsernames();
    }

    protected List<String> func_175777_e() {
        Collection var1 = MinecraftServer.getServer().worldServerForDimension(0).getScoreboard().getScoreObjectives();
        ArrayList var2 = Lists.newArrayList();

        for (ScoreObjective var4 : var1) {
            if (!var4.getCriteria().isReadOnly()) {
                var2.add(var4.getName());
            }
        }

        return var2;
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par0.length > 0 && par0[0].equals("entity") && par1 == 1;
    }
}
