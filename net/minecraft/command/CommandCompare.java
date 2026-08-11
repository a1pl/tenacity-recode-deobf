package net.minecraft.command;

import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;

public class CommandCompare extends CommandBase {
    @Override
    public String getCommandName() {
        return "testforblocks";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.compare.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 9) {
            throw new WrongUsageException("commands.compare.usage");
        }

        par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, 0);
        BlockPos var3 = parseBlockPos(par0, par1, 0, false);
        BlockPos var4 = parseBlockPos(par0, par1, 3, false);
        BlockPos var5 = parseBlockPos(par0, par1, 6, false);
        StructureBoundingBox var6 = new StructureBoundingBox(var3, var4);
        StructureBoundingBox var7 = new StructureBoundingBox(var5, var5.add(var6.func_175896_b()));
        int var8 = var6.getXSize() * var6.getYSize() * var6.getZSize();
        if (var8 > 524288) {
            throw new CommandException("commands.compare.tooManyBlocks", var8, 524288);
        }

        if (var6.minY >= 0 && var6.maxY < 256 && var7.minY >= 0 && var7.maxY < 256) {
            World var9 = par0.getEntityWorld();
            if (var9.isAreaLoaded(var6) && var9.isAreaLoaded(var7)) {
                boolean var10 = false;
                if (par1.length > 9 && par1[9].equals("masked")) {
                    var10 = true;
                }

                var8 = 0;
                BlockPos var11 = new BlockPos(var7.minX - var6.minX, var7.minY - var6.minY, var7.minZ - var6.minZ);
                BlockPos.MutableBlockPos var12 = new BlockPos.MutableBlockPos();
                BlockPos.MutableBlockPos var13 = new BlockPos.MutableBlockPos();

                for (int var14 = var6.minZ; var14 <= var6.maxZ; var14++) {
                    for (int var15 = var6.minY; var15 <= var6.maxY; var15++) {
                        for (int var16 = var6.minX; var16 <= var6.maxX; var16++) {
                            var12.set(var16, var15, var14);
                            var13.set(var16 + var11.getX(), var15 + var11.getY(), var14 + var11.getZ());
                            boolean var17 = false;
                            IBlockState var18 = var9.getBlockState(var12);
                            if (!var10 || var18.getBlock() != Blocks.air) {
                                if (var18 == var9.getBlockState(var13)) {
                                    TileEntity var19 = var9.getTileEntity(var12);
                                    TileEntity var20 = var9.getTileEntity(var13);
                                    if (var19 != null && var20 != null) {
                                        NBTTagCompound var21 = new NBTTagCompound();
                                        var19.writeToNBT(var21);
                                        var21.removeTag("x");
                                        var21.removeTag("y");
                                        var21.removeTag("z");
                                        NBTTagCompound var22 = new NBTTagCompound();
                                        var20.writeToNBT(var22);
                                        var22.removeTag("x");
                                        var22.removeTag("y");
                                        var22.removeTag("z");
                                        if (!var21.equals(var22)) {
                                            var17 = true;
                                        }
                                    } else if (var19 != null) {
                                        var17 = true;
                                    }
                                } else {
                                    var17 = true;
                                }

                                var8++;
                                if (var17) {
                                    throw new CommandException("commands.compare.failed");
                                }
                            }
                        }
                    }
                }

                par0.setCommandStat(CommandResultStats.Type.AFFECTED_BLOCKS, var8);
                notifyOperators(par0, this, "commands.compare.success", var8);
            } else {
                throw new CommandException("commands.compare.outOfWorld");
            }
        } else {
            throw new CommandException("commands.compare.outOfWorld");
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
                            : (par1.length == 10 ? getListOfStringsMatchingLastWord(par1, "masked", "all") : null)
                    )
            );
    }
}
