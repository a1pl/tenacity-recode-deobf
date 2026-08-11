package net.minecraft.command;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.World;

public class CommandShowSeed extends CommandBase {
    @Override
    public boolean canCommandSenderUseCommand(ICommandSender par0) {
        return MinecraftServer.getServer().isSinglePlayer() || super.canCommandSenderUseCommand(par0);
    }

    @Override
    public String getCommandName() {
        return "seed";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.seed.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        World var3 = par0 instanceof EntityPlayer
            ? ((EntityPlayer)par0).worldObj
            : MinecraftServer.getServer().worldServerForDimension(0);
        par0.addChatMessage(new ChatComponentTranslation("commands.seed.success", var3.getSeed()));
    }
}
