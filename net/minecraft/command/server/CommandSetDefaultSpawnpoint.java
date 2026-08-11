package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.network.play.server.S05PacketSpawnPosition;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandSetDefaultSpawnpoint extends CommandBase {
    @Override
    public String getCommandName() {
        return "setworldspawn";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.setworldspawn.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        BlockPos var3;
        if (par1.length == 0) {
            var3 = getCommandSenderAsPlayer(par0).getPosition();
        } else {
            if (par1.length != 3 || par0.getEntityWorld() == null) {
                throw new WrongUsageException("commands.setworldspawn.usage");
            }

            var3 = parseBlockPos(par0, par1, 0, true);
        }

        par0.getEntityWorld().setSpawnPoint(var3);
        MinecraftServer.getServer().getConfigurationManager().sendPacketToAllPlayers(new S05PacketSpawnPosition(var3));
        notifyOperators(par0, this, "commands.setworldspawn.success", var3.getX(), var3.getY(), var3.getZ());
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length > 0 && par1.length <= 3 ? func_175771_a(par1, 0, par2) : null;
    }
}
