package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldServer;

public class CommandTime extends CommandBase {
    @Override
    public String getCommandName() {
        return "time";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.time.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length > 1) {
            if (par1[0].equals("set")) {
                int var6;
                if (par1[1].equals("day")) {
                    var6 = 1000;
                } else if (par1[1].equals("night")) {
                    var6 = 13000;
                } else {
                    var6 = parseInt(par1[1], 0);
                }

                this.setTime(par0, var6);
                notifyOperators(par0, this, "commands.time.set", var6);
                return;
            }

            if (par1[0].equals("add")) {
                int var5 = parseInt(par1[1], 0);
                this.addTime(par0, var5);
                notifyOperators(par0, this, "commands.time.added", var5);
                return;
            }

            if (par1[0].equals("query")) {
                if (par1[1].equals("daytime")) {
                    int var4 = (int)(par0.getEntityWorld().getWorldTime() % 2147483647L);
                    par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, var4);
                    notifyOperators(par0, this, "commands.time.query", var4);
                    return;
                }

                if (par1[1].equals("gametime")) {
                    int var3 = (int)(par0.getEntityWorld().getTotalWorldTime() % 2147483647L);
                    par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, var3);
                    notifyOperators(par0, this, "commands.time.query", var3);
                    return;
                }
            }
        }

        throw new WrongUsageException("commands.time.usage");
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, "set", "add", "query")
            : (
                par1.length == 2 && par1[0].equals("set")
                    ? getListOfStringsMatchingLastWord(par1, "day", "night")
                    : (
                        par1.length == 2 && par1[0].equals("query")
                            ? getListOfStringsMatchingLastWord(par1, "daytime", "gametime")
                            : null
                    )
            );
    }

    protected void setTime(ICommandSender par0, int par1) {
        for (int var3 = 0; var3 < MinecraftServer.getServer().worldServers.length; var3++) {
            MinecraftServer.getServer().worldServers[var3].setWorldTime(par1);
        }
    }

    protected void addTime(ICommandSender par0, int par1) {
        for (int var3 = 0; var3 < MinecraftServer.getServer().worldServers.length; var3++) {
            WorldServer var4 = MinecraftServer.getServer().worldServers[var3];
            var4.setWorldTime(var4.getWorldTime() + par1);
        }
    }
}
