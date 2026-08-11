package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.NextTickListEntry;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;

public class CommandClone extends CommandBase {
    @Override
    public String getCommandName() {
        return "clone";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.clone.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 9) {
            throw new WrongUsageException("commands.clone.usage");
        }

        par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, 0);
        BlockPos var3 = parseBlockPos(par0, par1, 0, false);
        BlockPos var4 = parseBlockPos(par0, par1, 3, false);
        BlockPos var5 = parseBlockPos(par0, par1, 6, false);
        StructureBoundingBox var6 = new StructureBoundingBox(var3, var4);
        StructureBoundingBox var7 = new StructureBoundingBox(var5, var5.add(var6.func_175896_b()));
        int var8 = var6.getXSize() * var6.getYSize() * var6.getZSize();
        if (var8 > 32768) {
            throw new CommandException("commands.clone.tooManyBlocks", var8, 32768);
        }

        boolean var9 = false;
        Block var10 = null;
        int var11 = -1;
        if ((par1.length < 11 || !par1[10].equals("force") && !par1[10].equals("move")) && var6.intersectsWith(var7)) {
            throw new CommandException("commands.clone.noOverlap");
        }

        if (par1.length >= 11 && par1[10].equals("move")) {
            var9 = true;
        }

        if (var6.minY >= 0 && var6.maxY < 256 && var7.minY >= 0 && var7.maxY < 256) {
            World var12 = par0.getEntityWorld();
            if (var12.isAreaLoaded(var6) && var12.isAreaLoaded(var7)) {
                boolean var13 = false;
                if (par1.length >= 10) {
                    if (par1[9].equals("masked")) {
                        var13 = true;
                    } else if (par1[9].equals("filtered")) {
                        if (par1.length < 12) {
                            throw new WrongUsageException("commands.clone.usage");
                        }

                        var10 = getBlockByText(par0, par1[11]);
                        if (par1.length >= 13) {
                            var11 = parseInt(par1[12], 0, 15);
                        }
                    }
                }

                ArrayList var14 = Lists.newArrayList();
                ArrayList var15 = Lists.newArrayList();
                ArrayList var16 = Lists.newArrayList();
                LinkedList var17 = Lists.newLinkedList();
                BlockPos var18 = new BlockPos(var7.minX - var6.minX, var7.minY - var6.minY, var7.minZ - var6.minZ);

                for (int var19 = var6.minZ; var19 <= var6.maxZ; var19++) {
                    for (int var20 = var6.minY; var20 <= var6.maxY; var20++) {
                        for (int var21 = var6.minX; var21 <= var6.maxX; var21++) {
                            BlockPos var22 = new BlockPos(var21, var20, var19);
                            BlockPos var23 = var22.add(var18);
                            IBlockState var24 = var12.getBlockState(var22);
                            if ((!var13 || var24.getBlock() != Blocks.air)
                                && (
                                    var10 == null
                                        || var24.getBlock() == var10
                                            && (var11 < 0 || var24.getBlock().getMetaFromState(var24) == var11)
                                )) {
                                TileEntity var25 = var12.getTileEntity(var22);
                                if (var25 != null) {
                                    NBTTagCompound var26 = new NBTTagCompound();
                                    var25.writeToNBT(var26);
                                    var15.add(new CommandClone.StaticCloneData(var23, var24, var26));
                                    var17.addLast(var22);
                                } else if (!var24.getBlock().isFullBlock() && !var24.getBlock().isFullCube()) {
                                    var16.add(new CommandClone.StaticCloneData(var23, var24, (NBTTagCompound)null));
                                    var17.addFirst(var22);
                                } else {
                                    var14.add(new CommandClone.StaticCloneData(var23, var24, (NBTTagCompound)null));
                                    var17.addLast(var22);
                                }
                            }
                        }
                    }
                }

                if (var9) {
                    for (BlockPos var31 : var17) {
                        TileEntity var34 = var12.getTileEntity(var31);
                        if (var34 instanceof IInventory) {
                            ((IInventory)var34).clear();
                        }

                        var12.setBlockState(var31, Blocks.barrier.getDefaultState(), 2);
                    }

                    for (BlockPos var32 : var17) {
                        var12.setBlockState(var32, Blocks.air.getDefaultState(), 3);
                    }
                }

                ArrayList var30 = Lists.newArrayList();
                var30.addAll(var14);
                var30.addAll(var15);
                var30.addAll(var16);
                List var33 = Lists.reverse(var30);

                for (CommandClone.StaticCloneData var40 : var33) {
                    TileEntity var45 = var12.getTileEntity(var40.pos);
                    if (var45 instanceof IInventory) {
                        ((IInventory)var45).clear();
                    }

                    var12.setBlockState(var40.pos, Blocks.barrier.getDefaultState(), 2);
                }

                var8 = 0;

                for (CommandClone.StaticCloneData var41 : var30) {
                    if (var12.setBlockState(var41.pos, var41.blockState, 2)) {
                        var8++;
                    }
                }

                for (CommandClone.StaticCloneData var42 : var15) {
                    TileEntity var46 = var12.getTileEntity(var42.pos);
                    if (var42.compound != null && var46 != null) {
                        var42.compound.setInteger("x", var42.pos.getX());
                        var42.compound.setInteger("y", var42.pos.getY());
                        var42.compound.setInteger("z", var42.pos.getZ());
                        var46.readFromNBT(var42.compound);
                        var46.markDirty();
                    }

                    var12.setBlockState(var42.pos, var42.blockState, 2);
                }

                for (CommandClone.StaticCloneData var43 : var33) {
                    var12.notifyNeighborsRespectDebug(var43.pos, var43.blockState.getBlock());
                }

                List var39 = var12.func_175712_a(var6, false);
                if (var39 != null) {
                    for (NextTickListEntry var47 : var39) {
                        if (var6.isVecInside(var47.position)) {
                            BlockPos var48 = var47.position.add(var18);
                            var12.scheduleBlockUpdate(
                                var48,
                                var47.getBlock(),
                                (int)(var47.scheduledTime - var12.getWorldInfo().getWorldTotalTime()),
                                var47.priority
                            );
                        }
                    }
                }

                if (var8 <= 0) {
                    throw new CommandException("commands.clone.failed");
                }

                par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, var8);
                notifyOperators(par0, this, "commands.clone.success", var8);
            } else {
                throw new CommandException("commands.clone.outOfWorld");
            }
        } else {
            throw new CommandException("commands.clone.outOfWorld");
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
                        par1.length > 6 && par1.length <= 9
                            ? func_175771_a(par1, 6, par2)
                            : (
                                par1.length == 10
                                    ? getListOfStringsMatchingLastWord(par1, "replace", "masked", "filtered")
                                    : (
                                        par1.length == 11
                                            ? getListOfStringsMatchingLastWord(par1, "normal", "force", "move")
                                            : (
                                                par1.length == 12 && "filtered".equals(par1[9])
                                                    ? getListOfStringsMatchingLastWord(
                                                        par1, Block.blockRegistry.getKeys()
                                                    )
                                                    : null
                                            )
                                    )
                            )
                    )
            );
    }

    static class StaticCloneData {
        public final BlockPos pos;
        public final IBlockState blockState;
        public final NBTTagCompound compound;

        public StaticCloneData(BlockPos par0, IBlockState par1, NBTTagCompound par2) {
            this.pos = par0;
            this.blockState = par1;
            this.compound = par2;
        }
    }
}
