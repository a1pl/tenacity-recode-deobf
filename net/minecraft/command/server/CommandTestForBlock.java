package net.minecraft.command.server;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class CommandTestForBlock extends CommandBase {
    @Override
    public String getCommandName() {
        return "testforblock";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.testforblock.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 4) {
            throw new WrongUsageException("commands.testforblock.usage");
        }

        par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, 0);
        BlockPos var3 = parseBlockPos(par0, par1, 0, false);
        Block var4 = Block.getBlockFromName(par1[3]);
        if (var4 == null) {
            throw new NumberInvalidException("commands.setblock.notFound", par1[3]);
        }

        int var5 = -1;
        if (par1.length >= 5) {
            var5 = parseInt(par1[4], -1, 15);
        }

        World var6 = par0.getEntityWorld();
        if (!var6.isBlockLoaded(var3)) {
            throw new CommandException("commands.testforblock.outOfWorld");
        }

        NBTTagCompound var7 = new NBTTagCompound();
        boolean var8 = false;
        if (par1.length >= 6 && var4.hasTileEntity()) {
            String var9 = getChatComponentFromNthArg(par0, par1, 5).getUnformattedText();

            try {
                var7 = JsonToNBT.getTagFromJson(var9);
                var8 = true;
            } catch (NBTException var13) {
                throw new CommandException("commands.setblock.tagError", var13.getMessage());
            }
        }

        IBlockState var14 = var6.getBlockState(var3);
        Block var10 = var14.getBlock();
        if (var10 != var4) {
            throw new CommandException(
                "commands.testforblock.failed.tile",
                var3.getX(),
                var3.getY(),
                var3.getZ(),
                var10.getLocalizedName(),
                var4.getLocalizedName()
            );
        }

        if (var5 > -1) {
            int var11 = var14.getBlock().getMetaFromState(var14);
            if (var11 != var5) {
                throw new CommandException(
                    "commands.testforblock.failed.data", var3.getX(), var3.getY(), var3.getZ(), var11, var5
                );
            }
        }

        if (var8) {
            TileEntity var15 = var6.getTileEntity(var3);
            if (var15 == null) {
                throw new CommandException(
                    "commands.testforblock.failed.tileEntity", var3.getX(), var3.getY(), var3.getZ()
                );
            }

            NBTTagCompound var12 = new NBTTagCompound();
            var15.writeToNBT(var12);
            if (!NBTUtil.func_181123_a(var7, var12, true)) {
                throw new CommandException("commands.testforblock.failed.nbt", var3.getX(), var3.getY(), var3.getZ());
            }
        }

        par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, 1);
        notifyOperators(par0, this, "commands.testforblock.success", var3.getX(), var3.getY(), var3.getZ());
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length > 0 && par1.length <= 3
            ? func_175771_a(par1, 0, par2)
            : (par1.length == 4 ? getListOfStringsMatchingLastWord(par1, Block.blockRegistry.getKeys()) : null);
    }
}
