package net.minecraft.command;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;

public class CommandEntityData extends CommandBase {
    @Override
    public String getCommandName() {
        return "entitydata";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.entitydata.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 2) {
            throw new WrongUsageException("commands.entitydata.usage");
        }

        Entity var3 = getEntity(par0, par1[0]);
        if (var3 instanceof EntityPlayer) {
            throw new CommandException("commands.entitydata.noPlayers", var3.getDisplayName());
        }

        NBTTagCompound var4 = new NBTTagCompound();
        var3.writeToNBT(var4);
        NBTTagCompound var5 = (NBTTagCompound)var4.copy();

        NBTTagCompound var6;
        try {
            var6 = JsonToNBT.getTagFromJson(getChatComponentFromNthArg(par0, par1, 1).getUnformattedText());
        } catch (NBTException var8) {
            throw new CommandException("commands.entitydata.tagError", var8.getMessage());
        }

        var6.removeTag("UUIDMost");
        var6.removeTag("UUIDLeast");
        var4.merge(var6);
        if (var4.equals(var5)) {
            throw new CommandException("commands.entitydata.failed", var4.toString());
        }

        var3.readFromNBT(var4);
        notifyOperators(par0, this, "commands.entitydata.success", var4.toString());
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }
}
