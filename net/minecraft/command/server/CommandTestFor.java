package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandTestFor extends CommandBase {
    @Override
    public String getCommandName() {
        return "testfor";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.testfor.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 1) {
            throw new WrongUsageException("commands.testfor.usage");
        }

        Entity var3 = getEntity(par0, par1[0]);
        NBTTagCompound var4 = null;
        if (par1.length >= 2) {
            try {
                var4 = JsonToNBT.getTagFromJson(buildString(par1, 1));
            } catch (NBTException var6) {
                throw new CommandException("commands.testfor.tagError", var6.getMessage());
            }
        }

        if (var4 != null) {
            NBTTagCompound var5 = new NBTTagCompound();
            var3.writeToNBT(var5);
            if (!NBTUtil.func_181123_a(var4, var5, true)) {
                throw new CommandException("commands.testfor.failure", var3.getName());
            }
        }

        notifyOperators(par0, this, "commands.testfor.success", var3.getName());
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames())
            : null;
    }
}
