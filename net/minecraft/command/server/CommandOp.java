package net.minecraft.command.server;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandOp extends CommandBase {
    @Override
    public String getCommandName() {
        return "op";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.op.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length == 1 && par1[0].length() > 0) {
            MinecraftServer var3 = MinecraftServer.getServer();
            GameProfile var4 = var3.getPlayerProfileCache().getGameProfileForUsername(par1[0]);
            if (var4 == null) {
                throw new CommandException("commands.op.failed", par1[0]);
            }

            var3.getConfigurationManager().addOp(var4);
            notifyOperators(par0, this, "commands.op.success", par1[0]);
        } else {
            throw new WrongUsageException("commands.op.usage");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        if (par1.length == 1) {
            String var4 = par1[par1.length - 1];
            ArrayList var5 = Lists.newArrayList();

            for (GameProfile var9 : MinecraftServer.getServer().getGameProfiles()) {
                if (!MinecraftServer.getServer().getConfigurationManager().canSendCommands(var9)
                    && doesStringStartWith(var4, var9.getName())) {
                    var5.add(var9.getName());
                }
            }

            return var5;
        } else {
            return null;
        }
    }
}
