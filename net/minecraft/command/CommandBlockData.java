package net.minecraft.command;

import java.util.List;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class CommandBlockData extends CommandBase {
    @Override
    public String getCommandName() {
        return "blockdata";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.blockdata.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 4) {
            throw new WrongUsageException("commands.blockdata.usage");
        }

        par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, 0);
        BlockPos var3 = parseBlockPos(par0, par1, 0, false);
        World var4 = par0.getEntityWorld();
        if (!var4.isBlockLoaded(var3)) {
            throw new CommandException("commands.blockdata.outOfWorld");
        }

        TileEntity var5 = var4.getTileEntity(var3);
        if (var5 == null) {
            throw new CommandException("commands.blockdata.notValid");
        }

        NBTTagCompound var6 = new NBTTagCompound();
        var5.writeToNBT(var6);
        NBTTagCompound var7 = (NBTTagCompound)var6.copy();

        NBTTagCompound var8;
        try {
            var8 = JsonToNBT.getTagFromJson(getChatComponentFromNthArg(par0, par1, 3).getUnformattedText());
        } catch (NBTException var10) {
            throw new CommandException("commands.blockdata.tagError", var10.getMessage());
        }

        var6.merge(var8);
        var6.setInteger("x", var3.getX());
        var6.setInteger("y", var3.getY());
        var6.setInteger("z", var3.getZ());
        if (var6.equals(var7)) {
            throw new CommandException("commands.blockdata.failed", var6.toString());
        }

        var5.readFromNBT(var6);
        var5.markDirty();
        var4.markBlockForUpdate(var3);
        par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, 1);
        notifyOperators(par0, this, "commands.blockdata.success", var6.toString());
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length > 0 && par1.length <= 3 ? func_175771_a(par1, 0, par2) : null;
    }
}
