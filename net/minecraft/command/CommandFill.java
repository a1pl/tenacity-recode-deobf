package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class CommandFill extends CommandBase {
    @Override
    public String getCommandName() {
        return "fill";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.fill.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 7) {
            throw new WrongUsageException("commands.fill.usage");
        }

        par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, 0);
        BlockPos var3 = parseBlockPos(par0, par1, 0, false);
        BlockPos var4 = parseBlockPos(par0, par1, 3, false);
        Block var5 = CommandBase.getBlockByText(par0, par1[6]);
        int var6 = 0;
        if (par1.length >= 8) {
            var6 = parseInt(par1[7], 0, 15);
        }

        BlockPos var7 = new BlockPos(
            Math.min(var3.getX(), var4.getX()), Math.min(var3.getY(), var4.getY()), Math.min(var3.getZ(), var4.getZ())
        );
        BlockPos var8 = new BlockPos(
            Math.max(var3.getX(), var4.getX()), Math.max(var3.getY(), var4.getY()), Math.max(var3.getZ(), var4.getZ())
        );
        int var9 = (var8.getX() - var7.getX() + 1) * (var8.getY() - var7.getY() + 1) * (var8.getZ() - var7.getZ() + 1);
        if (var9 > 32768) {
            throw new CommandException("commands.fill.tooManyBlocks", var9, 32768);
        }

        if (var7.getY() >= 0 && var8.getY() < 256) {
            World var10 = par0.getEntityWorld();

            for (int var11 = var7.getZ(); var11 < var8.getZ() + 16; var11 += 16) {
                for (int var12 = var7.getX(); var12 < var8.getX() + 16; var12 += 16) {
                    if (!var10.isBlockLoaded(new BlockPos(var12, var8.getY() - var7.getY(), var11))) {
                        throw new CommandException("commands.fill.outOfWorld");
                    }
                }
            }

            NBTTagCompound var23 = new NBTTagCompound();
            boolean var24 = false;
            if (par1.length >= 10 && var5.hasTileEntity()) {
                String var13 = getChatComponentFromNthArg(par0, par1, 9).getUnformattedText();

                try {
                    var23 = JsonToNBT.getTagFromJson(var13);
                    var24 = true;
                } catch (NBTException var21) {
                    throw new CommandException("commands.fill.tagError", var21.getMessage());
                }
            }

            ArrayList var25 = Lists.newArrayList();
            var9 = 0;

            for (int var14 = var7.getZ(); var14 <= var8.getZ(); var14++) {
                for (int var15 = var7.getY(); var15 <= var8.getY(); var15++) {
                    for (int var16 = var7.getX(); var16 <= var8.getX(); var16++) {
                        BlockPos var17 = new BlockPos(var16, var15, var14);
                        if (par1.length >= 9) {
                            if (!par1[8].equals("outline") && !par1[8].equals("hollow")) {
                                if (par1[8].equals("destroy")) {
                                    var10.destroyBlock(var17, true);
                                } else if (par1[8].equals("keep")) {
                                    if (!var10.isAirBlock(var17)) {
                                        continue;
                                    }
                                } else if (par1[8].equals("replace") && !var5.hasTileEntity()) {
                                    if (par1.length > 9) {
                                        Block var18 = CommandBase.getBlockByText(par0, par1[9]);
                                        if (var10.getBlockState(var17).getBlock() != var18) {
                                            continue;
                                        }
                                    }

                                    if (par1.length > 10) {
                                        int var29 = CommandBase.parseInt(par1[10]);
                                        IBlockState var19 = var10.getBlockState(var17);
                                        if (var19.getBlock().getMetaFromState(var19) != var29) {
                                            continue;
                                        }
                                    }
                                }
                            } else if (var16 != var7.getX()
                                && var16 != var8.getX()
                                && var15 != var7.getY()
                                && var15 != var8.getY()
                                && var14 != var7.getZ()
                                && var14 != var8.getZ()) {
                                if (par1[8].equals("hollow")) {
                                    var10.setBlockState(var17, Blocks.air.getDefaultState(), 2);
                                    var25.add(var17);
                                }
                                continue;
                            }
                        }

                        TileEntity var30 = var10.getTileEntity(var17);
                        if (var30 != null) {
                            if (var30 instanceof IInventory) {
                                ((IInventory)var30).clear();
                            }

                            var10.setBlockState(var17, Blocks.barrier.getDefaultState(), var5 == Blocks.barrier ? 2 : 4);
                        }

                        IBlockState var31 = var5.getStateFromMeta(var6);
                        if (var10.setBlockState(var17, var31, 2)) {
                            var25.add(var17);
                            var9++;
                            if (var24) {
                                TileEntity var20 = var10.getTileEntity(var17);
                                if (var20 != null) {
                                    var23.setInteger("x", var17.getX());
                                    var23.setInteger("y", var17.getY());
                                    var23.setInteger("z", var17.getZ());
                                    var20.readFromNBT(var23);
                                }
                            }
                        }
                    }
                }
            }

            for (BlockPos var27 : var25) {
                Block var28 = var10.getBlockState(var27).getBlock();
                var10.notifyNeighborsRespectDebug(var27, var28);
            }

            if (var9 <= 0) {
                throw new CommandException("commands.fill.failed");
            }

            par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, var9);
            notifyOperators(par0, this, "commands.fill.success", var9);
        } else {
            throw new CommandException("commands.fill.outOfWorld");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length > 0 && par1.length <= 3
            ? func_175771_a(par1, 0, par2)
            : (
                par1.length > 3 && par1.length <= 6
                    ? func_175771_a(par1, 3, par2)
                    : (
                        par1.length == 7
                            ? getListOfStringsMatchingLastWord(par1, Block.blockRegistry.getKeys())
                            : (
                                par1.length == 9
                                    ? getListOfStringsMatchingLastWord(
                                        par1, "replace", "destroy", "keep", "hollow", "outline"
                                    )
                                    : (
                                        par1.length == 10 && "replace".equals(par1[8])
                                            ? getListOfStringsMatchingLastWord(par1, Block.blockRegistry.getKeys())
                                            : null
                                    )
                            )
                    )
            );
    }
}
