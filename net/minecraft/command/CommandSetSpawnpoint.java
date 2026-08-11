package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandSetSpawnpoint extends CommandBase {
    @Override
    public String getCommandName() {
        return "spawnpoint";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.spawnpoint.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length > 1 && par1.length < 4) {
            throw new WrongUsageException("commands.spawnpoint.usage");
        }

        EntityPlayerMP var3 = par1.length > 0 ? getPlayer(par0, par1[0]) : getCommandSenderAsPlayer(par0);
        BlockPos var4 = par1.length > 3 ? parseBlockPos(par0, par1, 1, true) : var3.getPosition();
        if (var3.worldObj != null) {
            var3.setSpawnPoint(var4, true);
            notifyOperators(
                par0, this, "commands.spawnpoint.success", var3.getName(), var4.getX(), var4.getY(), var4.getZ()
            );
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames())
            : (par1.length > 1 && par1.length <= 4 ? func_175771_a(par1, 1, par2) : null);
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }
}
