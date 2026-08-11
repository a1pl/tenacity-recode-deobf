package net.minecraft.command.server;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class CommandSetBlock extends CommandBase {
    @Override
    public String getCommandName() {
        return "setblock";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.setblock.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 4) {
            throw new WrongUsageException("commands.setblock.usage");
        }

        par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, 0);
        BlockPos var3 = parseBlockPos(par0, par1, 0, false);
        Block var4 = CommandBase.getBlockByText(par0, par1[3]);
        int var5 = 0;
        if (par1.length >= 5) {
            var5 = parseInt(par1[4], 0, 15);
        }

        World var6 = par0.getEntityWorld();
        if (!var6.isBlockLoaded(var3)) {
            throw new CommandException("commands.setblock.outOfWorld");
        }

        NBTTagCompound var7 = new NBTTagCompound();
        boolean var8 = false;
        if (par1.length >= 7 && var4.hasTileEntity()) {
            String var9 = getChatComponentFromNthArg(par0, par1, 6).getUnformattedText();

            try {
                var7 = JsonToNBT.getTagFromJson(var9);
                var8 = true;
            } catch (NBTException var12) {
                throw new CommandException("commands.setblock.tagError", var12.getMessage());
            }
        }

        if (par1.length >= 6) {
            if (par1[5].equals("destroy")) {
                var6.destroyBlock(var3, true);
                if (var4 == Blocks.air) {
                    notifyOperators(par0, this, "commands.setblock.success");
                    return;
                }
            } else if (par1[5].equals("keep") && !var6.isAirBlock(var3)) {
                throw new CommandException("commands.setblock.noChange");
            }
        }

        TileEntity var13 = var6.getTileEntity(var3);
        if (var13 != null) {
            if (var13 instanceof IInventory) {
                ((IInventory)var13).clear();
            }

            var6.setBlockState(var3, Blocks.air.getDefaultState(), var4 == Blocks.air ? 2 : 4);
        }

        IBlockState var10 = var4.getStateFromMeta(var5);
        if (!var6.setBlockState(var3, var10, 2)) {
            throw new CommandException("commands.setblock.noChange");
        }

        if (var8) {
            TileEntity var11 = var6.getTileEntity(var3);
            if (var11 != null) {
                var7.setInteger("x", var3.getX());
                var7.setInteger("y", var3.getY());
                var7.setInteger("z", var3.getZ());
                var11.readFromNBT(var7);
            }
        }

        var6.notifyNeighborsRespectDebug(var3, var10.getBlock());
        par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, 1);
        notifyOperators(par0, this, "commands.setblock.success");
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length > 0 && par1.length <= 3
            ? func_175771_a(par1, 0, par2)
            : (
                par1.length == 4
                    ? getListOfStringsMatchingLastWord(par1, Block.blockRegistry.getKeys())
                    : (par1.length == 6 ? getListOfStringsMatchingLastWord(par1, "replace", "destroy", "keep") : null)
            );
    }
}
